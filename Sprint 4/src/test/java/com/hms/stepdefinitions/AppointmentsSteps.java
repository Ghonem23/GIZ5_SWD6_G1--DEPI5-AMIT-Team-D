package com.hms.stepdefinitions;

import com.hms.driver.DriverFactory;
import com.hms.pages.appointments.AppointmentsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Cucumber step definitions mapping Gherkin scenarios for AppointmentsSteps.
 */
public class AppointmentsSteps {

    private static final DateTimeFormatter LOCAL_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");
    private final TestContext context;

    public AppointmentsSteps(TestContext context) {
        this.context = context;
    }

    private AppointmentsPage page() {
        return new AppointmentsPage(DriverFactory.getDriver());
    }

    private String uniqueFutureSlot() {
        int days = 60 + ThreadLocalRandom.current().nextInt(300);
        int minutes = ThreadLocalRandom.current().nextInt(24 * 60);
        return LocalDateTime.now().plusDays(days)
                .withHour(0).withMinute(0).withSecond(0).withNano(0)
                .plusMinutes(minutes)
                .format(LOCAL_FORMAT);
    }

    @When("the administrator books an appointment for patient {int} with doctor {int} at a valid future slot with prefix {string}")
    public void bookValidAppointment(int patientIdx, int doctorIdx, String prefix) {
        context.activeAppointmentReason = prefix + "-" + System.currentTimeMillis();
        page().bookAppointment(patientIdx, doctorIdx, uniqueFutureSlot(), context.activeAppointmentReason);
    }

    @Then("the booked appointment should appear in patient {int} appointments list")
    public void verifyBookedAppointmentListed(int patientIdx) {
        AppointmentsPage appointmentsPage = page();
        appointmentsPage.loadAppointments(patientIdx);
        Assert.assertTrue(appointmentsPage.isReasonListed(context.activeAppointmentReason, 10));
    }

    @When("the administrator attempts to book an appointment for patient {int} with doctor {int} in the past with prefix {string}")
    public void attemptPastAppointment(int patientIdx, int doctorIdx, String prefix) {
        context.activeAppointmentReason = prefix + "-" + System.currentTimeMillis();
        String yesterday = LocalDateTime.now().minusDays(1).format(LOCAL_FORMAT);
        page().bookAppointment(patientIdx, doctorIdx, yesterday, context.activeAppointmentReason);
    }

    @Then("a message containing {string} should be displayed and the appointment should not be saved")
    public void verifyPastRejected(String expectedText) {
        AppointmentsPage appointmentsPage = page();
        Assert.assertTrue(appointmentsPage.isMessageDisplayed(expectedText, 5));
        appointmentsPage.loadAppointments(1);
        Assert.assertFalse(appointmentsPage.isReasonListed(context.activeAppointmentReason, 3));
    }

    @When("the administrator books an initial appointment for patient {int} with doctor {int} at a future slot")
    public void bookInitialSlot(int patientIdx, int doctorIdx) {
        context.sharedAppointmentSlot = uniqueFutureSlot();
        context.activeAppointmentReason = "AUTO-EDGE-1-" + System.currentTimeMillis();
        AppointmentsPage appointmentsPage = page();
        appointmentsPage.bookAppointment(patientIdx, doctorIdx, context.sharedAppointmentSlot, context.activeAppointmentReason);
        appointmentsPage.loadAppointments(patientIdx);
        Assert.assertTrue(appointmentsPage.isReasonListed(context.activeAppointmentReason, 10));
    }

    @When("the administrator attempts to book patient {int} with doctor {int} at the exact same slot")
    public void attemptDoubleBooking(int patientIdx, int doctorIdx) {
        context.conflictAppointmentReason = "AUTO-EDGE-2-" + System.currentTimeMillis();
        page().bookAppointment(patientIdx, doctorIdx, context.sharedAppointmentSlot, context.conflictAppointmentReason);
    }

    @Then("a conflict message containing {string} should be displayed and patient {int} booking should not be saved")
    public void verifyConflictRejected(String expectedMsg, int patientIdx) {
        AppointmentsPage appointmentsPage = page();
        Assert.assertTrue(appointmentsPage.isMessageDisplayed(expectedMsg, 5));
        appointmentsPage.loadAppointments(patientIdx);
        Assert.assertFalse(appointmentsPage.isReasonListed(context.conflictAppointmentReason, 3));
    }
}

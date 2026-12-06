package com.hms.tests.appointments;

import com.hms.pages.appointments.AppointmentsPage;
import com.hms.base.AdminBaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Appointments automation - 3 scenarios (Admin console).
 * Rule from the team guide: assertions live HERE, locators live in AppointmentsPage.
 * Login / driver setup come from AdminBaseTest (not repeated).
 */
public class AppointmentsTest extends AdminBaseTest {

    private static final DateTimeFormatter LOCAL_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private AppointmentsPage appointmentsPage;

    @BeforeMethod
    public void openAppointmentsTab() {
        dashboardPage.openAppointments();                
        appointmentsPage = new AppointmentsPage(driver); 
    }

    // ---------------------------------------------------------------
    // 1) POSITIVE  (TC_03): valid booking appears in "Appointments by Patient"
    // ---------------------------------------------------------------
    @Test(priority = 1,
          description = "TC_03 [Positive] Booking with valid data shows the appointment under Appointments by Patient")
    public void bookValidAppointmentAppearsInPatientList() {
        String reason = uniqueReason("AUTO-POS");

        appointmentsPage.bookAppointment(1, 1, uniqueFutureSlot(), reason);
        appointmentsPage.loadAppointments(1);

        Assert.assertTrue(appointmentsPage.isReasonListed(reason, 10),
                "The new appointment should be listed for the patient after Load Appointments");
    }

    // ---------------------------------------------------------------
    // 2) NEGATIVE  (TC_11): past date must be rejected
    // ---------------------------------------------------------------
    @Test(priority = 2,
          description = "TC_11 [Negative] Booking with a past date is rejected and not saved")
    public void bookAppointmentWithPastDateIsRejected() {
        String reason = uniqueReason("AUTO-NEG");
        String yesterday = LocalDateTime.now().minusDays(1).format(LOCAL_FORMAT);

        appointmentsPage.bookAppointment(1, 1, yesterday, reason);

        Assert.assertTrue(appointmentsPage.isMessageDisplayed("future", 5),
                "A 'must be future date' validation message should be displayed");

        appointmentsPage.loadAppointments(1);
        Assert.assertFalse(appointmentsPage.isReasonListed(reason, 3),
                "The rejected appointment must not be saved");
    }

    // ---------------------------------------------------------------
    // 3) EDGE  (TC_12): same doctor + same date/time for a different patient
    // ---------------------------------------------------------------
    @Test(priority = 3,
          description = "TC_12 [Edge] Double booking the same doctor at the same date/time is prevented")
    public void doubleBookingSameDoctorSameTimeIsPrevented() {
        String slot = uniqueFutureSlot();
        String firstReason  = uniqueReason("AUTO-EDGE-1");
        String secondReason = uniqueReason("AUTO-EDGE-2");

        // precondition: first booking (patient 1 + doctor 1) succeeds
        appointmentsPage.bookAppointment(1, 1, slot, firstReason);
        appointmentsPage.loadAppointments(1);
        Assert.assertTrue(appointmentsPage.isReasonListed(firstReason, 10),
                "Precondition failed: the first appointment was not created");

        // action: different patient (2), same doctor (1), same slot
        appointmentsPage.bookAppointment(2, 1, slot, secondReason);

        Assert.assertTrue(appointmentsPage.isMessageDisplayed("already has an appointment", 5),
                "A 'Doctor already has an appointment' conflict message should be displayed");

        appointmentsPage.loadAppointments(2);
        Assert.assertFalse(appointmentsPage.isReasonListed(secondReason, 3),
                "The conflicting appointment must not be saved");
    }

    // ---------------- unique test data (guide: use unique fake data) ----------------

    private String uniqueReason(String prefix) {
        return prefix + "-" + System.currentTimeMillis();
    }

    /** A random future slot (60-360 days ahead) so runs never collide with existing doctor bookings. */
    private String uniqueFutureSlot() {
        int days = 60 + ThreadLocalRandom.current().nextInt(300);
        int minutes = ThreadLocalRandom.current().nextInt(24 * 60);
        return LocalDateTime.now().plusDays(days)
                .withHour(0).withMinute(0).withSecond(0).withNano(0)
                .plusMinutes(minutes)
                .format(LOCAL_FORMAT);
    }
}

package com.hms.utils.admissions;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Unique test data for the Admissions module, so tests can be re-run
 * without hitting the "patient email already exists" rule.
 */
public final class AdmissionTestData {

    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
    private static final DateTimeFormatter HTML_DATETIME_LOCAL = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

    private AdmissionTestData() {
    }

    public record PatientData(String fullName, String email, String phone, String dateOfBirth) {
    }

    public record AdmissionData(String ward, String reason, String admitDateTime) {
    }

    private static String stamp() {
        return LocalDateTime.now().format(STAMP);
    }

    /** Normal patient: plain ASCII name, valid email, past date of birth. */
    public static PatientData newPatient(String label) {
        String s = stamp();
        return new PatientData(
                "Auto " + label + " " + s,
                "auto." + label.toLowerCase() + "." + s + "@example.com",
                "+20 100 123 4567",
                "1990-05-15");
    }

    /** Patient whose name has an accent, an apostrophe and a hyphen; email uses a "+" tag. */
    public static PatientData newPatientWithSpecialCharacters() {
        String s = stamp();
        return new PatientData(
                "Zoë O'Brien-Smith " + s,
                "edge+" + s + "@example.com",
                "+20 (100) 123-4567",
                "1985-12-31");
    }

    public static AdmissionData newAdmission(String ward, String reason) {
        return new AdmissionData(ward, reason, nowForDateTimeLocal());
    }

    /** Value format required by an HTML datetime-local input. */
    public static String nowForDateTimeLocal() {
        return LocalDateTime.now().withSecond(0).withNano(0).format(HTML_DATETIME_LOCAL);
    }
}

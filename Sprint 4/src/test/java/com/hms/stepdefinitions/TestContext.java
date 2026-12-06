package com.hms.stepdefinitions;

import com.hms.pages.DashboardPage;
import com.hms.utils.admissions.AdmissionTestData.PatientData;

/**
 * Core framework component for TestContext.
 */
public class TestContext {
    public DashboardPage dashboardPage;
    public PatientData activePatient;
    public String generatedEmail;
    public String generatedName;
    public String generatedSpecialization;
    public int initialRowCount;
    public String activeInvoiceDescription;
    public String rejectedInvoiceDescription;
    public String activeAppointmentReason;
    public String conflictAppointmentReason;
    public String sharedAppointmentSlot;
}

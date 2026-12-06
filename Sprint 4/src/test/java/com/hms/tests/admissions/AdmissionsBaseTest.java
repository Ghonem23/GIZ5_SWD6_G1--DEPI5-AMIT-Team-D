package com.hms.tests.admissions;

import com.hms.base.AdminBaseTest;
import org.testng.Reporter;

/**
 * Base class for the Admissions module tests. Login as Admin and driver handling
 * come from the shared AdminBaseTest; this only adds numbered step logging
 * (shown in the console and in the TestNG report).
 */
public abstract class AdmissionsBaseTest extends AdminBaseTest {

    protected void step(String description) {
        Reporter.log("STEP: " + description, true);
    }
}

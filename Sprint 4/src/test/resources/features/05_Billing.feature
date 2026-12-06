Feature: Billing and Invoices

  Background:
    Given the administrator is logged in on the dashboard

  @Positive @Regression
  Scenario: E2E-01 Create invoice, load it, and pay it
    Given a freshly registered patient is available for billing
    When the administrator creates an invoice of amount "5000" with prefix "general checkup" for that patient
    Then the invoice should appear as "UNPAID" with amount "Rs 5000"
    When the administrator pays the invoice
    Then the invoice status should change to "PAID" and persist after reload

  @Negative @Regression
  Scenario: E2E-02 Invalid invoices are not saved
    Given a freshly registered patient is available for billing
    When the administrator submits an empty invoice form
    Then the invoice form should be blocked by browser validation
    When the administrator attempts invoices with amounts "-500" and "0" alongside a valid control invoice of "100"
    Then only the valid control invoice should be saved for that patient

  @Edge @Regression
  Scenario: E2E-03 Minimum amount 0.01 and Arabic description
    Given a freshly registered patient is available for billing
    When the administrator creates an invoice of amount "0.01" with prefix "عمليه" for that patient
    Then the invoice should appear as "UNPAID" with amount "Rs 0.01" and can be paid
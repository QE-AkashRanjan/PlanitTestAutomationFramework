@ContactPageValidations
Feature: Contact Page Validations

  Scenario: On click of Submit button proper validation messages are displayed when mandatory fields are empty
    Given the user is on the Home page
    When user navigates to Contact page
    And user clicks the submit button
    Then validate that all mandatory fields along with header displays error messages
    When user populates Forename as "Peter" Email as "peter.example@planit.net.au" Message as "Sample"
    Then validate that all error messages are gone
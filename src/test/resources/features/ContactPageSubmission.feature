@ContactPageSubmission
Feature: Contact Page Submission

  Scenario Outline: Validate successful data submission after filling all mandatory fields and clicking Submit button
    Given the user is on the Home page
    And user navigates to Contact page
    When user populates Forename as "<Forename>" Email as "<Email>" Message as "<Message>"
    And user clicks the submit button
    Then validate that data is submitted successfully for "<Forename>"
    Examples:
      | Forename  |  Email              | Message          |
      | Peter     | peter@example.com   | Sample message 1 |
      | Charles   | Charles@example.com | Sample message 2 |
      | John      | John@example.com    | Sample message 3 |
      | Rocky     | Rocky@example.com   | Sample message 4 |
      | David     | David@example.com   | Sample message 5 |


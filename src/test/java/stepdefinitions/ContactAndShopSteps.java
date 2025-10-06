package stepdefinitions;

import config.ConfigManager;
import core.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;
import pages.ContactPage;

public class ContactAndShopSteps {
    WebDriver driver = DriverFactory.getDriver();
    ContactPage contactPage = new ContactPage(driver);
    SoftAssert softAssert = new SoftAssert();

    @Given("the user is on the Home page")
    public void the_user_is_on_the_home_page() {
       driver.get(ConfigManager.get("baseUrl"));
    }

    @When("user navigates to Contact page")
    public void user_navigates_to_contact_page() {
        contactPage.clickContact();
        contactPage.uniquePageIdentifierIsDisplayed();
    }

    @When("user clicks the submit button")
    public void user_clicks_the_submit_button() {
        contactPage.clickSubmit();
    }

    @Then("validate that all mandatory fields along with header displays error messages")
    public void validate_that_all_mandatory_fields_along_with_header_displays_error_messages() {
        softAssert.assertEquals(contactPage.getWelcomeErrorText(), "We welcome your feedback - but we won't get it unless you complete the form correctly.", "Welcome error is not displayed properly");
        softAssert.assertEquals(contactPage.getForenameErrorText(), "Forename is required", "Forename error is not displayed properly");
        softAssert.assertEquals(contactPage.getEmailErrorText(), "Email is required", "Email error is not displayed properly");
        softAssert.assertEquals(contactPage.getMessageErrorText(), "Message is required", "Message error is not displayed properly");
        softAssert.assertAll();
    }

    @When("user populates Forename as {string} Email as {string} Message as {string}")
    public void user_populates_forename_as_email_as_message_as(String foreName, String email, String message) {
        contactPage.enterForename(foreName);
        contactPage.enterEmail(email);
        contactPage.enterMessage(message);
    }

    @Then("validate that all error messages are gone")
    public void validate_that_all_error_messages_are_gone() {
        softAssert.assertEquals(contactPage.getWelcomeErrorText(), "We welcome your feedback - tell it how it is.", "Welcome is not displayed properly");
        softAssert.assertFalse(contactPage.isForenameErrorVisible(), "Forename error is not disappeared properly");
        softAssert.assertFalse(contactPage.isEmailErrorVisible(), "Email error is not disappeared properly");
        softAssert.assertFalse(contactPage.isMessageErrorVisible(), "Message error is not disappeared properly");
        softAssert.assertAll();
    }

    @Then("validate that data is submitted successfully for {string}")
    public void validateDataIsSubmittedSuccessfullyFor(String foreName) {
        softAssert.assertEquals(contactPage.getMessageSuccessMsgText(), "Thanks "+foreName+", we appreciate your feedback.", "Success message is not displayed properly");
        softAssert.assertAll();
    }
}

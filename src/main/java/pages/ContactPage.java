package pages;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class ContactPage extends BasePage{
    private WebDriver driver;

    @FindBy(xpath = "//a[contains(.,'Contact')]")
    private WebElement lnk_Contact;

    @FindBy(xpath = "//input[@name='forename']")
    private WebElement tbx_foreName;

    @FindBy(xpath = "//input[@name='forename']/../span")
    private WebElement lbl_foreNameErrMsg;

    @FindBy(xpath = "//input[@name='email']")
    private WebElement tbx_email;

    @FindBy(xpath = "//span[text()='Email is required']")
    private WebElement lbl_emailErrMsg;

    @FindBy(xpath = "//textarea[@name='message']")
    private WebElement ta_message;

    @FindBy(xpath = "//textarea[@name='message']/../span")
    private WebElement lbl_messageErrMsg;

    @FindBy(xpath = "//a[.='Submit']")
    private WebElement btn_submit;

    @FindBy(xpath = "(//div[contains(@class,'container-fluid')])[2]/div/div/div")
    private WebElement lbl_welcomeMsg;

    @FindBy(xpath = "//div[contains(@class,'alert alert-success')]")
    private WebElement lbl_successMsg;

    public ContactPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickContact() {
        lnk_Contact.click();
        log.info("Contact link clicked");
    }

    public void enterForename(String foreName) {
        tbx_foreName.sendKeys(foreName);
        log.info("Entered data in Forename field");
    }

    public void enterEmail(String emailAddress) {
        tbx_email.sendKeys(emailAddress);
        log.info("Entered data in Email field");
    }

    public void enterMessage(String message) {
        ta_message.sendKeys(message);
        log.info("Entered data in Message field");
    }

    public void clickSubmit(){
        btn_submit.click();
        log.info("Clicked Submit button");
    }

    public String getWelcomeErrorText(){
        return lbl_welcomeMsg.getText();
    }

    public String getForenameErrorText(){
        return lbl_foreNameErrMsg.getText();
    }

    public String getEmailErrorText(){
        return lbl_emailErrMsg.getText();
    }

    public String getMessageErrorText(){
        return lbl_messageErrMsg.getText();
    }

    public String getMessageSuccessMsgText(){
        new WaitUtils(driver).waitForElementVisible(lbl_successMsg,20);
        return lbl_successMsg.getText();
    }

    public boolean isForenameErrorVisible() {
        try {
            lbl_foreNameErrMsg.isDisplayed();
            return true;
        }
       catch(NoSuchElementException e) {
           return false;
       }
    }

    public boolean isEmailErrorVisible() {
        try {
            lbl_emailErrMsg.isDisplayed();
            return true;
        }
        catch(NoSuchElementException e) {
            return false;
        }
    }

    public boolean isMessageErrorVisible() {
        try {
            lbl_messageErrMsg.isDisplayed();
            return true;
        }
        catch(NoSuchElementException e) {
            return false;
        }
    }

    @Override
    public void uniquePageIdentifierIsDisplayed() {
        new WaitUtils(driver).waitForElementVisible(btn_submit,5);
    }
}

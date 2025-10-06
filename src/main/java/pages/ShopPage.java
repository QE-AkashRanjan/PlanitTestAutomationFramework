package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class ShopPage extends BasePage {
    private WebDriver driver;

    @FindBy(xpath = "//a[text()='Shop']")
    private WebElement lnk_Shop;

    @FindBy(xpath = "(//a[text()='Buy'])[1]")
    private WebElement btn_buy;

    public ShopPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public WebElement selectProductsAndGetPrice(String productName, String productQuantity){
        WebElement productPrice=driver.findElement(By.xpath("//h4[text()='"+productName+"']/../p/span"));

        for (int i=0;i<Integer.parseInt(productQuantity);i++){
            WebElement buyButton=driver.findElement(By.xpath("//h4[text()='"+productName+"']/../p/a"));
            buyButton.click();
        }
        log.info("Product {} selected and price {} is captured", productName, productPrice.getText());
        return productPrice;
    }

    @Override
    public void uniquePageIdentifierIsDisplayed() {
        new WaitUtils(driver).waitForElementVisible(btn_buy,5);
    }

    public void navigateToShopPage() {
        lnk_Shop.click();
        log.info("Clicked on Shop link");
    }
}

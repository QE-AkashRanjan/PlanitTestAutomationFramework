package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.WaitUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CartPage extends BasePage{
    private WebDriver driver;
    List<List<String>> tableData;
    double calculatedTotal=0;

    @FindBy(xpath = "//a[contains(.,'Cart')]")
    private WebElement lnk_Cart;

    @FindBy(xpath = "//tfoot/tr[1]/td")
    private WebElement lbl_ActualTotal;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    public void navigateToCartPage() {
        lnk_Cart.click();
    }

    public void getCartData(){
        new WaitUtils(driver).waitABit(5);
        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
        tableData = new ArrayList<>();
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.tagName("td"));
            List<String> rowData = new ArrayList<>();
            for (int i = 0; i < cells.size(); i++) {
                if (i == 2) { // third column (index starts at 0)
                    WebElement inputBox = cells.get(i).findElement(By.tagName("input"));
                    rowData.add(inputBox.getAttribute("value"));
                } else {
                    rowData.add(cells.get(i).getText().trim());
                }
            }
            tableData.add(rowData);
            log.info("Cart data retrieved");
        }
    }

    public void validateSubtotal(){
        System.out.println("Total rows: "+tableData.size());
        for (int i = 0; i < tableData.size(); i++) {
            String priceText = tableData.get(i).get(1).replace("$", "");
            String quantityText = tableData.get(i).get(2);
            String subtotalText = tableData.get(i).get(3).replace("$", "");
            double price = Double.parseDouble(priceText);
            int quantity = Integer.parseInt(quantityText);
            double subtotal = Double.parseDouble(subtotalText);
            calculatedTotal=calculatedTotal+subtotal;
            double expectedSubtotal = price * quantity;
            Assert.assertEquals(subtotal, expectedSubtotal,"Subtotal mismatch for product: " + tableData.get(i).get(0));
            log.info("Actual Subtotal matches expected Subtotal");
        }
    }
    public void validatePriceForEachProduct(HashMap<String, String> productPrices) {
        System.out.println("Total rows: "+tableData.size());
        for (int i = 0; i < tableData.size(); i++) {
            double expectedPrice = Double.parseDouble(productPrices.get(tableData.get(i).get(0)).replace("$", ""));
            double ActualPrice = Double.parseDouble(tableData.get(i).get(1).replace("$", ""));
            Assert.assertEquals(ActualPrice, expectedPrice,"Price mismatch for product: " + tableData.get(i).get(0));
            log.info("Price on the Cart page matches with the price on the Shop page");
        }
    }
    @Override
    public void uniquePageIdentifierIsDisplayed() {
        new WaitUtils(driver).waitForElementVisible(lnk_Cart,5);
    }

    public void validateTotalAmount() {
        Double ActualTotal=Double.parseDouble(lbl_ActualTotal.getText().split(":")[1].trim());
        Assert.assertEquals(ActualTotal,calculatedTotal,"Actual Total is not equal to Calculated Total");
        log.info("Actual Total amount matches with the expected Total amount");
    }
}

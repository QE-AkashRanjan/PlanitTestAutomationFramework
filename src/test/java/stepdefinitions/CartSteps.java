package stepdefinitions;

import core.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.ShopPage;
import utils.WaitUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CartSteps {
    WebDriver driver = DriverFactory.getDriver();
    ShopPage shopPage = new ShopPage(driver);
    CartPage cartPage = new CartPage(driver);
    SoftAssert softAssert = new SoftAssert();
    public HashMap<String,String> productPrices=new HashMap<>();

    @And("user navigates to Shop page")
    public void user_navigates_to_shop_page() {
        shopPage.navigateToShopPage();
    }

    @And("user buys following products")
    public void user_buys_following_products(DataTable dataTable) {
        List<Map<String, String>> productsList = dataTable.asMaps(String.class, String.class);
        new WaitUtils(driver).waitABit(5);
        for (Map<String, String> prods : productsList) {
            WebElement productPrice=shopPage.selectProductsAndGetPrice(prods.get("productName"), prods.get("productQuantity"));
            productPrices.put(prods.get("productName"),productPrice.getText());
            System.out.println("Prices captured");
        }
    }

    @And("user navigates to Cart page")
    public void user_navigates_to_cart_page() {
       cartPage.navigateToCartPage();
    }

    @Then("validate that subtotal of each product is correct")
    public void validates_that_subtotal_of_each_product_is_correct() {
    cartPage.getCartData();
    cartPage.validateSubtotal();
    }

    @And("validate that price for each product is correct")
    public void validate_that_price_for_each_product_is_correct() {
        cartPage.validatePriceForEachProduct(productPrices);
    }

    @And("validate that total is equal to the sum of sub totals")
    public void validate_that_total_is_equal_to_the_sum_of_sub_totals() {
        cartPage.validateTotalAmount();
    }
}
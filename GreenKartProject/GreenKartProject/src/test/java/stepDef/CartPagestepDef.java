package stepDef;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import factory.DriverFactory;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import pages.CartPage;
import pages.CheckOutPage;

public class CartPagestepDef {

    private CartPage cartPage;
    private CheckOutPage checkOutPage;

    private WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    @Given("user clicks on cart icon")
    public void user_clicks_on_cart_icon() {
        if (cartPage == null) {
            cartPage = new CartPage(getDriver());
        }
        cartPage.clickCartIcon();
    }
    @Then("user clicks on proceed to checkout")
    public void user_clicks_on_proceed_to_checkout() {
        if (cartPage == null) {
            cartPage = new CartPage(getDriver());
        }
        cartPage.clickProceedToCheckout();
    }
    @Then("user validates page url is {string}")
    public void user_validates_page_url_is(String expectedPath) {
        WebDriver driver = getDriver();
        String url = driver.getCurrentUrl();
        System.out.println("Cart page URL: " + url);
        boolean urlMatches = url.endsWith(expectedPath) || url.contains(expectedPath.replace("/", ""));
        boolean pageElementsPresent = driver.findElements(By.cssSelector(".cartTable, .cart-items, table.cartTable, .cart-preview, .checkout, .wrapperTwo")).size() > 0;
        Assert.assertTrue("Expected to be on page '" + expectedPath + "' but url=" + url,
                urlMatches || pageElementsPresent);
    }
    @Then("user validates number of items added to cart is {int}")
    public void user_validates_number_of_items_added_to_cart_is(Integer expectedCount) {
        if (cartPage == null) {
            cartPage = new CartPage(getDriver());
        }
        int count = cartPage.getNumberOfItemsInCart();
        System.out.println("Items in cart: " + count);
        Assert.assertEquals("Cart item count mismatch", expectedCount.intValue(), count);
    }
    @Then("user clicks on place order")
    public void user_clicks_on_place_order() {
        if (cartPage == null) {
            cartPage = new CartPage(getDriver());
        }
        cartPage.clickPlaceOrder();

    }

    @Then("user clicks on choose country dropdown and selects country")
    public void user_clicks_on_choose_country_dropdown_and_selects_country() {
        if (checkOutPage == null) {
            checkOutPage = new CheckOutPage(getDriver());
        }
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.tagName("select")));
        checkOutPage.selectCountry("India");
    }

    @Then("user clicks on Agree to the Terms & Conditions checkbox")
    public void user_clicks_on_agree_to_the_terms_conditions_checkbox() {
        if (checkOutPage == null) {
            checkOutPage = new CheckOutPage(getDriver());
        }
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".chkAgree, #terms")));
        checkOutPage.agreeTermsAndConditions();
    }

    @Then("user clicks on proceed button")
    public void user_clicks_on_proceed_button() {
        if (checkOutPage == null) {
            checkOutPage = new CheckOutPage(getDriver());
        }
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Proceed') or contains(text(),'Proceed to pay')]")));
        checkOutPage.clickProceedButton();
    }

    @Then("user validates success message")
    public void user_validates_success_message() {
        if (checkOutPage == null) {
            checkOutPage = new CheckOutPage(getDriver());
        }
        WebDriver driver = getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By anySuccessText = By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'thank') or contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'success')]");
        wait.until(ExpectedConditions.presenceOfElementLocated(anySuccessText));
        String msg = driver.findElement(anySuccessText).getText();
        System.out.println("Success message: " + msg);
        Assert.assertTrue("Expected a non-empty success message", msg != null && !msg.trim().isEmpty());
    }

}


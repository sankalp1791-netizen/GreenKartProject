package stepDef;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import factory.DriverFactory;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.ProductPage;

public class ProductPagestepDef {

	private ProductPage productPage;

	private WebDriver getDriver() {
		return DriverFactory.getDriver();
	}

	@Given("user is on the product page")
	public void user_is_on_the_product_page() {
		Assert.assertNotNull("Driver should be initialized", getDriver());
	}

	@When("user validates the URL")
	public void user_validates_the_url() {
		WebDriver driver = getDriver();
		String url = driver.getCurrentUrl();
		System.out.println("Current URL: " + url);
		Assert.assertEquals("User should be on the landing page", "https://rahulshettyacademy.com/seleniumPractise/#/", url);
	}

	@Then("user validates {string} title")
	public void user_validates_title(String itemName) {
		if (productPage == null) {
			productPage = new ProductPage(getDriver());
		}
		Assert.assertTrue("Product '" + itemName + "' should be displayed on the page", productPage.isProductDisplayed(itemName));
	}

	@Then("user click on add to cart button for {string}")
	public void user_click_on_add_to_cart_button_for(String itemName) {
		if (productPage == null) {
			productPage = new ProductPage(getDriver());
		}
		productPage.addProductToCart(itemName);
	}

}

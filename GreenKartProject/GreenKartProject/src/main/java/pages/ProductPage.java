package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ProductPage {

	private WebDriver driver;
	private static final String PRODUCT_CSS = ".product";
	private static final String PRODUCT_NAME_CSS = "h4.product-name";
	private static final String ADD_TO_CART_BUTTON_CSS = ".product-action button";
	private static final int WAIT_TIMEOUT_SECONDS = 20;

	@FindBy(css = ".product")
	private List<WebElement> products;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean isProductDisplayed(String productName) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS));
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(PRODUCT_CSS)));
		List<WebElement> currentProducts = driver.findElements(By.cssSelector(PRODUCT_CSS));
		for (WebElement p : currentProducts) {
			String name = p.findElement(By.cssSelector(PRODUCT_NAME_CSS)).getText();
			if (name.toLowerCase().contains(productName.toLowerCase())) {
				return true;
			}
		}
		return false;
	}

	public void addProductToCart(String productName) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS));
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(PRODUCT_CSS)));
		List<WebElement> currentProducts = driver.findElements(By.cssSelector(PRODUCT_CSS));
		for (WebElement p : currentProducts) {
			String name = p.findElement(By.cssSelector(PRODUCT_NAME_CSS)).getText();
			if (name.toLowerCase().contains(productName.toLowerCase())) {
				WebElement addBtn = p.findElement(By.cssSelector(ADD_TO_CART_BUTTON_CSS));
				wait.until(ExpectedConditions.elementToBeClickable(addBtn));
				addBtn.click();
				return;
			}
		}
		throw new RuntimeException("Product not found: " + productName);
	}
}

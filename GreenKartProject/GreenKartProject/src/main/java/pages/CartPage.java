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

public class CartPage {

	private WebDriver driver;

	@FindBy(css = "a.cart-icon img, .cart-icon, .cart")
	private WebElement cartIcon;
	private By proceedToCheckout = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT') or contains(.,'Proceed To Checkout')]");
	private By placeOrder = By.xpath("//button[contains(text(),'Place Order') or contains(text(),'PLACE ORDER')]");

	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void clickCartIcon() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By[] selectors = new By[] {
				By.cssSelector("a.cart-icon"),
//				By.cssSelector(".cart-icon"),
//				By.cssSelector(".cart")
		};
		for (By sel : selectors) {
			try {
				wait.until(ExpectedConditions.elementToBeClickable(sel));
				driver.findElement(sel).click();
				return;
			} catch (Exception ignored) {
			}
		}
		try {
			wait.until(ExpectedConditions.elementToBeClickable(cartIcon));
			cartIcon.click();
		} catch (Exception e) {
			throw new RuntimeException("Unable to click cart icon", e);
		}
	}

	public void clickProceedToCheckout() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckout));
		driver.findElement(proceedToCheckout).click();
	}

	public int getNumberOfItemsInCart() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		List<WebElement> productNameElems = driver.findElements(By.cssSelector(".cartTable tbody tr td.product-name, .cartTable .product-name, .cart-items .product-name, .cart-items tr .product-name"));
		if (!productNameElems.isEmpty()) {
			int attempts = 0;
			while (attempts < 3) {
				try {
					java.util.Set<String> names = new java.util.HashSet<>();
					for (WebElement e : driver.findElements(By.cssSelector(".cartTable tbody tr td.product-name, .cartTable .product-name, .cart-items .product-name, .cart-items tr .product-name"))) {
						String text = e.getText().trim();
						if (!text.isEmpty()) names.add(text);
					}
					if (!names.isEmpty()) return names.size();
					break;
				} catch (org.openqa.selenium.StaleElementReferenceException sere) {
					attempts++;
					try { Thread.sleep(250); } catch (InterruptedException ignored) {}
				}
			}
		}
		List<WebElement> rows = driver.findElements(By.cssSelector(".cartTable tbody tr, table.cartTable tbody tr, .cart-items tr"));
		return rows.size();
	}

	public void clickPlaceOrder() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(placeOrder));
		driver.findElement(placeOrder).click();
	}

}

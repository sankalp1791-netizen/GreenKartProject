package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckOutPage {

	private WebDriver driver;

	@FindBy(tagName = "select")
	private WebElement countrySelect;

	@FindBy(css = ".chkAgree, #terms")
	private WebElement checkBox;

	@FindBy(xpath = "//button[contains(text(),'Proceed') or contains(text(),'Proceed to pay')]")
	private WebElement proceedBtn;

	@FindBy(css = ".wrapperTwo .promoInfo, .success-msg, .alert-success")
	private WebElement successMsgElem;

	public CheckOutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void selectCountry(String country) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(countrySelect));
		try {
			Select sel = new Select(countrySelect);
			sel.selectByVisibleText(country);
		} catch (Exception e) {			// fallback: sendKeys
			countrySelect.sendKeys(country);
		}
	}

	public void agreeTermsAndConditions() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(checkBox));
		checkBox.click();
	}

	public void clickProceedButton() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(proceedBtn));
		proceedBtn.click();
	}

	public String getSuccessMessage() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(successMsgElem));
			return successMsgElem.getText();
		} catch (Exception e) {
			return "";
		}
	}
}

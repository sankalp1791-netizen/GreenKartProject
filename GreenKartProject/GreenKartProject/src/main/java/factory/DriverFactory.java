package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Properties;


public class DriverFactory {

    public WebDriver driver;
    public static ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();

    public WebDriver initBrowser(Properties prop) {
        String browser = prop.getProperty("browser");
        System.out.println("Browser is : " + browser);

        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            threadLocal.set(new ChromeDriver());

        } else if (browser.equalsIgnoreCase("firefox")) {

            WebDriverManager.firefoxdriver().setup();
            threadLocal.set(new FirefoxDriver() );
        }else {
            System.out.println("please enter a valid browser");

        }
        getDriver().get(prop.getProperty("url"));
        return getDriver();
    }

    public static WebDriver getDriver(){
        return threadLocal.get();
    }

    public static void quitDriver(){
        if (threadLocal.get() != null) {
            threadLocal.get().quit();
            threadLocal.remove();
        }
    }
}

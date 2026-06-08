package appHooks;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.ConfigReader;

import java.util.Properties;

public class ApplicationHooks {

	private DriverFactory driverFactory;
	private Properties prop;

	@Before
	public void launchBrowser() {
		driverFactory = new DriverFactory();
		prop = ConfigReader.initProp();
		driverFactory.initBrowser(prop);
	}

	@After
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}

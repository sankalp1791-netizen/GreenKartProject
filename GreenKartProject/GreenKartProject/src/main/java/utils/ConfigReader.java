package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	public static Properties initProp() {
		Properties prop = new Properties();
		String path = System.getProperty("user.dir") + "/src/test/resources/config/config.properties";
		try (FileInputStream fis = new FileInputStream(path)) {
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}

}

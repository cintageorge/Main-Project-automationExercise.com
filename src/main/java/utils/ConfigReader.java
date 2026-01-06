package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	private static Properties properties;
	
	public static void init() {
		
		try {
			FileInputStream file= new FileInputStream("src/test/resources/config/config.properties");
			properties= new Properties();
			properties.load(file);
		}
		catch(IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Config.properties file not found");
			
		}
		
	}
	
	public static String getProperty(String key) {
		
		/*if( properties==null) {
			init();
		}*/
		return properties.getProperty(key);
	}

}

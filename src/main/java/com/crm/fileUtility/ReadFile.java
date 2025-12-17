package com.crm.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadFile {
	public static String getData(String key) throws IOException {
		FileInputStream fis = new FileInputStream(".\\src\\main\\resources\\config.properties");
		Properties prop = new Properties();
		prop.load(fis);
		return prop.getProperty(key);
		
	}

}

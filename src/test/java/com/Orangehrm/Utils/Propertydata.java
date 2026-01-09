package com.Orangehrm.Utils;

import java.io.FileInputStream;
import java.util.Properties;

public class Propertydata {
	public static String getData(String filename, String key) throws Exception {
		FileInputStream instream = new FileInputStream(".//locators//"+filename+".properties");
		Properties pro = new Properties();
		pro.load(instream);
		return pro.getProperty(key);
		
	}
	

}

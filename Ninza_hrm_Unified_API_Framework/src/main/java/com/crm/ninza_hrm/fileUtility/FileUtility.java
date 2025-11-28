package com.crm.ninza_hrm.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * @author Subrat Kumar Sahoo
 * 
 * This class contains all the reusable methods related to files.
 */
public class FileUtility {

	/**
	 * This method is used to get data from the Properties file.
	 * @param key
	 * @return 
	 * @throws IOException 
	 */
	public String getDataFromPropertyFile(String key) throws IOException
	{
		
		FileInputStream fis=new FileInputStream("./src/test/resources/TestData/environmentConfigurationData.properties");
		
		Properties pro=new Properties();
		
		pro.load(fis);
		
		return pro.getProperty(key);
	}
	
	
}

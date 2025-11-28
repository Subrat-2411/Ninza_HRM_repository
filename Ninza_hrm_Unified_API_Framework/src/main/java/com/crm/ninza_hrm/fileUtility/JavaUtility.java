package com.crm.ninza_hrm.fileUtility;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

/**
 * @author Subrat Kumar Sahoo
 * This class contains reusable methods related to the java.
 * 
 */
public class JavaUtility {

	
	/**
	 * This method is used to generate Random Number within the limit.
	 * @return
	 */
	public int getRandomNumber()
	{
		
		Random ran=new Random();
		
		return ran.nextInt(2000);
	}
	
	/**
	 * This method is used to get random number based on the Specified upper limit.
	 * @param upperLimit
	 * @return
	 */
	public int getRandomNumber(int upperLimit)
	{
		
		Random ran=new Random();
		
		return ran.nextInt(upperLimit);
	}
	/**
	 * This method is used to get System Date and Time .
	 * @return
	 */
	public String getSystemdate()
	{
		Date date=new Date();
		
		return date.toString();
		
		
	}
	
	/**
	 * This method is used to get date in specified format like 'dd/MM/yyyy' .
	 * @return
	 */
	public String getDateInSpecifiedFormat()
	{
		
		Date date=new Date();
		
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
		
		return sdf.format(date);
	}
	
}

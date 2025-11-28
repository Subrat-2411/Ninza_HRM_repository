package com.crm.ninza_hrm.apiUtility;

import java.util.List;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

/**
 * @author Subrat Kumar Sahoo
 * 
 * This class conains reusable methods related to RestAssured.
 */
public class RestAssuredUtility {

	/**
	 * This method is used to get data from complex json response body.
	 * @param resp
	 * @param jsonPath
	 * @return
	 */
	public String getDataFromJsonPath(Response resp,String jsonPath)
	{
		
		List<String> list = JsonPath.read(resp.asString(), jsonPath);
		
		return list.get(0).toString();
	}
	
	/**
	 * This method is used to get data from complex XML response body.
	 * @param resp
	 * @param xmlPath
	 * @return
	 */
	public String getDataFromXMLPath(Response resp,String xmlPath)
	{
		
		List<String> list = JsonPath.read(resp.asString(), xmlPath);
		
		return list.get(0).toString();
	}
	
	/**
	 * This method is used to verify json data with expected value.
	 * @param resp
	 * @param jsonPath
	 * @param expectedValue
	 * @return
	 */
	public boolean verifyJSONData(Response resp,String jsonPath,String expectedValue)
	{
		List<String> list = JsonPath.read(resp.asString(), jsonPath);
		
		boolean flag = false;
		
		for(String st:list)
		{
			if(st.equals(expectedValue))
			{
				
				flag=true;
			}
		}
		
		if(flag==true)
			System.out.println(expectedValue+" is available in the response body.");
		
		else
			System.out.println(expectedValue+" is not available in the response body.");
		
		return flag;
	
	}
	
	
}

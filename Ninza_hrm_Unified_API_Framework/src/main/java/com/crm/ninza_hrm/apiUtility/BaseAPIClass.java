package com.crm.ninza_hrm.apiUtility;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.crm.ninza_hrm.fileUtility.DataBaseUtility;
import com.crm.ninza_hrm.fileUtility.FileUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
/**
 * @author Subrat Kumar Sahoo
 * This class contains all the precondition and post condition which is required for all the API TestScripts.
 */
public class BaseAPIClass {

	public FileUtility futil=new FileUtility();
	
	public DataBaseUtility dutil=new DataBaseUtility();
	
	public static RequestSpecification reqSpec;
	
	public static ResponseSpecification resSpec;
	
	
	@BeforeSuite
	public void configBS() throws IOException, SQLException
	{
//		dutil.getDBConnection();
		
		RequestSpecBuilder reqBuild=new RequestSpecBuilder();
		
		reqBuild.setBaseUri(futil.getDataFromPropertyFile("Base_URI"));
		
		reqBuild.setContentType(ContentType.JSON);
		
		reqSpec=reqBuild.build();
		
		ResponseSpecBuilder resBuild=new ResponseSpecBuilder();
		
		resBuild.expectContentType(ContentType.JSON);
		
		
		
		
	}
	
	@AfterSuite
	public void configAS()
	{
		
//		dutil.closeDBConnection();
	}
}

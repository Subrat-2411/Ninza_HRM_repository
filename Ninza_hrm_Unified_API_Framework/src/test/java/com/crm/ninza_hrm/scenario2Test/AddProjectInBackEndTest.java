package com.crm.ninza_hrm.scenario2Test;


/*Create a Project in the Backend and get a Project in the Database, Validate it in the FrontEnd*/

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

import com.crm.ninza_hrm.apiUtility.BaseAPIClass;
import com.crm.ninza_hrm.constants.endpointsTest.IEndPoints;
import com.crm.ninza_hrm.fileUtility.ExcelUtility;
import com.crm.ninza_hrm.fileUtility.JavaUtility;
import com.crm.ninza_hrm.pojoUtility.ProjectTest;

import io.restassured.response.Response;


public class AddProjectInBackEndTest extends BaseAPIClass{

	ExcelUtility eutil=new ExcelUtility();
	
	JavaUtility jutil=new JavaUtility();
	
	static String projectId;
	
	static String projectname;
	@Test
	public void addProjectInBackendTest() throws IOException, SQLException
	{
		String projectName = eutil.getStringDataFromExcelFile("createProject", 1, 0)+jutil.getRandomNumber();

		String createdBy = eutil.getStringDataFromExcelFile("createProject", 1, 1);

		String projectStatus = eutil.getStringDataFromExcelFile("createProject", 1, 2);
		
		ProjectTest project=new ProjectTest(projectName, createdBy, 0, projectStatus);
		
		Response resp = given()
		    
		   .spec(reqSpec)
		   
		   .body(project)
		   
		   .log().all()
		   
		.when()
		
		   .post(IEndPoints.addProject);
		
		resp.then()
		
		    .statusCode(201)
		    
		    .log().all();
		
		projectId=resp.jsonPath().get("projectId");
		
		projectname=resp.jsonPath().get("projectName");
		
		System.out.println(projectId+" ---->  "+projectname);
		
		dutil.getDBConnection();
		
		dutil.verifyData("select * from project", 4, projectname);
		
	}
	
}

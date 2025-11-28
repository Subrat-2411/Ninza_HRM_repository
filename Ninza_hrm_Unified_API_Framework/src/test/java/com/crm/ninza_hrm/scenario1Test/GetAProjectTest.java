package com.crm.ninza_hrm.scenario1Test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.ninza_hrm.apiUtility.BaseAPIClass;
import com.crm.ninza_hrm.constants.endpointsTest.IEndPoints;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.SQLException;

public class GetAProjectTest extends BaseAPIClass{

	
	@Test
	public void getAProject() throws SQLException, IOException
	{
	
		String projectId=AddProjectTest.projectID;
		
		String createdprojectName=AddProjectTest.createdProjectName;
		
		Response resp=given()
		
		  .spec(reqSpec)
		  
		  .pathParam("projectId", projectId)
		  
		.when()
		  
		   .get(IEndPoints.getProject);
		
		
		resp.then()
		
		    .log().all();
		
		resp.then().assertThat().statusCode(200);
		
		String PROJECTNAME=resp.jsonPath().get("projectName");
		
		Assert.assertTrue(PROJECTNAME.equals(createdprojectName), "Project is not Verified in the BackEnd.");
		
		System.out.println("Project is Verified in the BackEnd.");
		
//		dutil.getDBConnection();
		
		dutil.verifyData("select * from project", 4, createdprojectName);
		
		
	}
}

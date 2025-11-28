package com.crm.ninza_hrm.scenario3Test;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

import com.crm.ninza_hrm.apiUtility.BaseAPIClass;
import com.crm.ninza_hrm.constants.endpointsTest.IEndPoints;
import com.crm.ninza_hrm.fileUtility.ExcelUtility;
import com.crm.ninza_hrm.fileUtility.JavaUtility;
import com.crm.ninza_hrm.pojoUtility.ProjectTest;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

/*Create a Project in the Database and update the Project in the Backend, delete it in the FrontEnd*/

public class AddProjectInDatabaseTest extends BaseAPIClass{

	
//	DataBaseUtility dutil=new DataBaseUtility();
	
	ExcelUtility eutil=new ExcelUtility();
	
	JavaUtility jutil=new JavaUtility();
	
	static String projectName;
	
	@Test
	public void addProjectInDataBaseTest() throws IOException, SQLException
	{
		
		projectName = eutil.getStringDataFromExcelFile("createProject", 1, 0)+jutil.getRandomNumber();

		String createdBy = eutil.getStringDataFromExcelFile("createProject", 1, 1);

		String projectStatus = eutil.getStringDataFromExcelFile("createProject", 1, 2);
		
		String updatedStatus=eutil.getStringDataFromExcelFile("createProject", 2, 2);
		
		String projectID=eutil.getStringDataFromExcelFile("createProject", 1, 3)+jutil.getRandomNumber(5000);
		
		String createdDate=jutil.getDateInSpecifiedFormat();
		
		/*ProjectId _> CreatedBy -> CreatedDate -> ProjectName -> projectStatus -> TeamSize*/
		
		dutil.executeNonSelectQuery("insert into project values('"+projectID+"','"+createdBy+"','"+createdDate+"','"+projectName+"','"+projectStatus+"',0);");
		
		
		// Update it through API
		ProjectTest project=new ProjectTest(projectName,createdBy,0,updatedStatus);
		
		Response resp = given()
				
		   .spec(reqSpec)
		   
		   .pathParam("projectId", projectID)
		   
		   .body(project)
		   
		   .log().all()
		   
		 .when()
		 
		    .patch(IEndPoints.updateProject);
		
		resp.then().statusCode(200);
		
		resp.then().log().all();
		
		System.out.println(projectID+" -> "+projectName+" -> "+projectStatus+" -> "+createdBy+" -> "+updatedStatus);
		
	}
}

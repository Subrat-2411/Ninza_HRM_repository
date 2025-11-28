package practice;

import org.testng.annotations.Test;

import com.crm.ninza_hrm.pojoUtility.ProjectTest;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.Random;

public class JsonSchemaValidatorTest {

	String projectId;
	@Test
	public void addProjectTest()
	{
		
		Random ran=new Random();
		
		int ranNum=ran.nextInt(2000);
		
		ProjectTest project=new ProjectTest("Ninza_HRM_API_RA_"+ranNum, "Sohan", 0, "OnGoing");
		
		Response resp = given()
		   .contentType(ContentType.JSON)
		   
		   .body(project)
		   
		   .log().all()
		   
		.when()
		
		   .post("http://49.249.28.218:8091/addProject");
		    
		resp.then().assertThat().statusCode(201);
		
		resp.then().log().all();
		
		projectId=resp.jsonPath().get("projectId");
		
		resp.then().body(JsonSchemaValidator.matchesJsonSchema(new File("./src/test/resources/TestData/jsonschema.json")));
		
	}
	@Test
	public void deleteProjectTest()
	{
		
//		Random ran=new Random();
		
//		int ranNum=ran.nextInt(2000);
		
//		ProjectTest project=new ProjectTest("Ninza_HRM_API_RA_"+ranNum, "Sohan", 0, "OnGoing");
		
		Response resp = given()
		   .contentType(ContentType.JSON)
		   
//		   .body(project)
		   
		   .log().all()
		   
		.when()
		
		   .delete("http://49.249.28.218:8091/project/"+projectId);
		    
		resp.then().assertThat().statusCode(204);
		
		resp.then().log().all();
		
//		resp.then().body(JsonSchemaValidator.matchesJsonSchema(new File("./src/test/resources/TestData/jsonschema.json")));
		
		System.out.println(projectId+" is Deleted Successfully.");
	}
	
	
}

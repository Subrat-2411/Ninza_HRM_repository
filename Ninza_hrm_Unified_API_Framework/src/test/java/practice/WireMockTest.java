package practice;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;



public class WireMockTest {

	
	@Test
	public void debitCard()
	{
		JSONObject jobj=new JSONObject();
		
		jobj.put("debitCardNum", "1234567887654321");
		
		jobj.put("cvv", "543");
		
		jobj.put("expDate", "28/30");
		
		Response resp = given()
		
		   .contentType(ContentType.JSON)
		   
		   .body(jobj)
		   
		.when()
		    .post("http://localhost:9999/debitCard");
		
		resp.then()
		
		  .log().all();
	}
}

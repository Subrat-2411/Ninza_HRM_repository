package practice;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GraphQLTest {

	@Test
	public void graphQLTest() {
		String query = "{ getAllProjects{ projectId projectName status } }";

		given()

		       
				.contentType(ContentType.JSON)

				.body(query)

				.log().all()

				.when()

				.post("http://49.249.28.218:8091/getAll")

				.then()

				.assertThat().statusCode(200)

				.log().all();

	}

	@Test
	public void graphQLCustomizedTest() {
		String query = "{ getAllProjects{ projectName status } }";

		given()

				.contentType(ContentType.JSON)

				.body(query)

				.log().all()
				

				.when()

				.post("http://49.249.28.218:8091/getAll")

				.then()

				.assertThat().statusCode(200)

				.log().all();
	}
	
	@Test
	public void graphQLCustomizedAddProjectTest() {
		String query = "  mutation { addProject( projectName: \"Project Name\", teamSize: 5, createdBy: \"John Doe\", createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy createdOn status } }";

		given()

				.contentType(ContentType.JSON)

				.body(query)

				.log().all()
				

				.when()

				.post("http://49.249.28.218:8091/addProject-graphql")

				.then()

				.assertThat().statusCode(201)

				.log().all();
	}
	


	@Test
	public void graphQLCustomizedGetProjectTest() {
		String query = " { findProject(projectId:\"NH_PROJ_1236\"){ projectId projectName status createdBy } }";

		given()

				.contentType(ContentType.JSON)

				.body(query)

				.log().all()
				

				.when()

				.post("http://49.249.28.218:8091/getProjectByProjectId")

				.then()

				.assertThat().statusCode(200)

				.log().all();
	}
	
	@Test
	public void graphQLCustomizedUpdateProjectTest() {
		String query = " mutation { updateProject( projectId: \"NH_PROJ_1236\" projectName: \"TekSystems\", teamSize: 0, createdBy: \"John Dengu\", createdOn: \"2024-07-05\", status: \"Created\" ) { projectId projectName teamSize createdBy  status } }";

		given()

				.contentType(ContentType.JSON)

				.body(query)

				.log().all()
				

				.when()

				.post("http://49.249.28.218:8091/updateProject-graphql")

				.then()

				.assertThat().statusCode(200)

				.log().all();
	}


	
	
}

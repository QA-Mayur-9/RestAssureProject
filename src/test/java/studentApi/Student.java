package studentApi;

import org.testng.Assert;
import org.testng.annotations.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.List;

public class Student {
	private static Object createdID;
	
	
	@Test(priority=1)
	public void createStudent() {
	    HashMap<String, Object> data = new HashMap<>();
	    data.put("id", 10);
	    data.put("name", "Debu");
	    data.put("location", "Bangal");
	    data.put("phone", 9876597968L);
	    data.put("courses", List.of("Java", "Python"));

	   
	    Response response = 
	        given()
	            .contentType("application/json")
	            .body(data)
	        .when()
	            .post("http://localhost:3000/Student/")
	        .then()
	            .statusCode(201)
	            .body("id", equalTo(createdID))
	            .extract().response();

	    createdID = response.jsonPath().getInt("id");
	    Assert.assertEquals(createdID, 10, "ID in response should match input ID");

	    System.out.println("Created student: " + response.asString());
	}

	@Test(priority=2,dependsOnMethods="createStudent")
	public void studentGetRequest() {

		
		Response response = given()
				
				.when().get("http://localhost:3000/Student/"+createdID)
				
				.then().statusCode(200)
				.extract()
				.response();

		JsonPath jsonpath = response.jsonPath();

		List<Integer> ids = jsonpath.getList("id");
		Assert.assertTrue(ids.contains(10), "id is present in the list");

		System.out.println("All student names: " + ids);

		// to check name or particular key's value
		List<HashMap<String, Object>> students = jsonpath.getList("");

//		System.out.println("Students with name 'Mayur':");

		// Loop through and print names matching "Mayur"

		for (HashMap<String, Object> student : students) {
	        if ("Debu".equals(student.get("name"))) {
	            System.out.println(student.get("id")); // print full student details
	            break;
	        }
	    }



	}

}

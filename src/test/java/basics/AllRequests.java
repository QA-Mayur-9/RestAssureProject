package basics;
import org.testng.annotations.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;



public class AllRequests {
	String userId;
	
	@Test(priority=1)
	public void getRequest() {
		
//		RestAssured.baseURI = "https://reqres.in/api";

        given()
            .header("x-api-key", "reqres-free-v1")  // ✅ Add API key here
        .when()
            .get("https://reqres.in/api/users")
        .then()
            .statusCode(200)
//            .body("ID", equalTo("mayur"))
            .log().all();
		
	}
	
	
	@Test(priority=2)
	public void postRequest() {
		
//		RestAssured.baseURI = "https://reqres.in/api";
		HashMap<String,Object> data = new HashMap<String,Object>();
		data.put("name", "mayur");
		data.put("job", "QA");
		data.put("email", "mayur@123.gmai.com");
		data.put("password","mayur@123");
		
        Response response ; 
        		response =given()
        	.header("x-api-key", "reqres-free-v1")  // ✅ Add API key here
            .contentType("application/json")
            .body(data)
            
            
        .when()
            .post("https://reqres.in/api/users");
            
            
        
        		userId =response.jsonPath().getString("id");
        		
//        		int userIdInt = Integer.parseInt(userId);
        		
        		System.out.println("User ID: " + userId);
        /*
        .then()
            .statusCode(201)
            .body("data[0].first_name", equalTo("Michael"))
            .log().all();
            
            */
		
	}
	
	@Test(priority=3,dependsOnMethods = "postRequest")
	public void getSpecificResponse() {
		
//		RestAssured.baseURI = "https://reqres.in/api";

        given()
            .header("x-api-key", "reqres-free-v1")  // ✅ Add API key here
        .when()
            .get("https://reqres.in/api/users/"+userId)
        .then()
            .statusCode(200)
//            .body("ID", equalTo("mayur"))
            .log().all();
		
	}
	
	
	

}

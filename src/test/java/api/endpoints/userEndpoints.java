package api.endpoints;
import static io.restassured.RestAssured.*;

import api.payloads.User;
import io.restassured.http.*;
import io.restassured.response.Response;


//userEndpoints.java
//created for CRUD operatins to the user API.

public class userEndpoints {
	 
	 public static Response createuser(User payload)
	{
		 Response response=given()
		 .contentType(ContentType.JSON)
		 .accept(ContentType.JSON)
		 .body(payload)
		 .when()
		 .post(Routes.post_url);
	
		 return response;
	}
	 
	 public static Response getUser(String userName)
	{
		 Response response=given()
         .pathParam("username", userName)
		 .when()
		 .get(Routes.get_url);
	
		 return response;
	}
	 public static Response Updateuser(User payload,String userName)
		{
			 Response response=given()
			 .contentType(ContentType.JSON)
			 .accept(ContentType.JSON)
			 .pathParam("username", userName)
			 .body(payload)
			 .when()
			 .put(Routes.post_url);
		
			 return response;
		}
	 public static Response deleteUser(String userName)
		{
			 Response response=given()
	         .pathParam("username", userName)
			 .when()
			 .delete(Routes.delete_url);
		
			 return response;
		}

	
}

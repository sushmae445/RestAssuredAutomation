package api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.userEndpoints;
import api.payloads.User;
import api.utilities.Dataprovider;
import io.restassured.response.Response;

public class DDrivenTests {
	
	@Test(priority=1,dataProvider="Data",dataProviderClass=Dataprovider.class)
	public void testPostuesr(String userID,String userName,String fname,String lname,String useremail,String pwd,String Phnum)
	{
		User userPayload=new User();
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(userName);
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setEmail(useremail);
		userPayload.setPassword(pwd);
		userPayload.setPhone(Phnum);
		
		Response response=userEndpoints.createuser(userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),201);
	}
	@Test(priority=1,dataProvider="userNames",dataProviderClass=Dataprovider.class)
	public void testDeleteuserByName(String userName)
	{
		
		Response response=userEndpoints.deleteUser(userName);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),204);
	}


}

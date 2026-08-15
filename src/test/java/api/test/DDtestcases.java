package api.test;
import org.testng.Assert;
import api.utilities.dataProviders;
import org.testng.annotations.Test;

import api.endpoints.userEndPoints;
import api.payload.User;
import io.restassured.response.Response;
//here we two ddriven  testing one is sending multiple post requests
//and the other is sending multiple usernames that were created and d
//deleting them so two data providers methods are there 
public class DDtestcases {
@Test(priority = 1,dataProvider = "Data",dataProviderClass = dataProviders.class)
	public void testPostUsers(String UserID,String Username,String FirstName, 
			String LastName,String Email, String Password,String Phone ) {
		//now we need to create a payload and tell it to set values
	//from the excel sheet
	User payload=new User();
	payload.setId(Integer.parseInt(UserID));
	payload.setUsername(Username);
	payload.setFirstName(FirstName);
	payload.setLastName(LastName);
	payload.setEmail(Email);
	payload.setPassword(Password);
	payload.setPhone(Phone);
	
	Response response=userEndPoints.createUser(payload);
	response.then().log().all();
	Assert.assertEquals(response.getStatusCode(), 200);
}
@Test(priority = 2,dataProvider = "UserNames",dataProviderClass = dataProviders.class)
public void testDeleteUser(String Username) {
	Response response=userEndPoints.deleteUser(Username);
	Assert.assertEquals(response.getStatusCode(), 200);
}



}

	



package api.test;
import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

import org.apache.logging.log4j.*;
import org.checkerframework.common.returnsreceiver.qual.This;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userEndPoints;
import api.endpoints.userEndPoints2;
import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class testUser2 {
Faker faker= new Faker();
User payload=new User();
public Logger logger;
	
@BeforeClass
public void setupData() {
	payload.setId(faker.idNumber().hashCode());
	payload.setUsername(faker.name().username());
	payload.setFirstName(faker.name().firstName());
	payload.setLastName(faker.name().lastName());
	payload.setEmail(faker.internet().emailAddress());
	payload.setPassword(faker.internet().password());
	payload.setPhone(faker.phoneNumber().cellPhone());
	//logs
	logger=LogManager.getLogger(this.getClass());
}
@Test(priority=1)
public void testPostUser() {
	logger.info("***************Creating user***********");
	Response response=userEndPoints2.createUser(payload);
	response.then().log().all();
	Assert.assertEquals(response.getStatusCode(), 200);
	
	logger.info("***************User is created ***********");

	
}
@Test(priority=2)
public void getUserByName() {
	logger.info("***************Reading User Info***********");

Response response=	userEndPoints.readUser(this.payload.getUsername());
	response.then().log().all();
	//CHAI ASSERTION
	response.then().log().body().statusCode(200);
	logger.info("***************User Info Is Displayed***********");

	
	//Assert.assertEquals(response.getStatusCode(), 200);TEST NG ASSERTION
}

@Test(priority = 3)
public void updateUserData() {
	logger.info("***************Updating User***********");

	payload.setFirstName(faker.name().firstName());
	payload.setLastName(faker.name().lastName());
	payload.setEmail(faker.internet().emailAddress());
	Response response=	userEndPoints2.updateUser(this.payload.getUsername(),payload);
       response.then().log().all();
	
	Assert.assertEquals(response.getStatusCode(), 200);
	logger.info("***************User Updated Successfully***********");

//validate data after update
	Response responseafterUpdate=	userEndPoints2.readUser(this.payload.getUsername());
	
	//CHAI ASSERTION
	responseafterUpdate.then().log().body().statusCode(200);

}

@Test(priority = 4)

public void testDeleteUserByName() {
	logger.info("***************Deleting User***********");

	Response response=userEndPoints2.deleteUser(this.payload.getUsername());
	Assert.assertEquals(response.getStatusCode(), 200);
	logger.info("***************User Deleted Successfully***********");

	
}
}






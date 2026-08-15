package api.endpoints;
import static io.restassured.RestAssured.*;

import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


//created to perform CRUD operations for user module
public class userEndPoints2 {
    //here we have to first create method to load data from 
	//routes.properties file
	static ResourceBundle getURL(){
	ResourceBundle routes= ResourceBundle.getBundle("routes");
	return routes;
	}
public static Response createUser(User Payload){
	//here we hace to get url first
	//here getURL returns route and from that we need to extract 
	//post_url
	String post_url =getURL().getString("post_url");
		Response response =given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(Payload)
		.when()
		.post(post_url);
		return response;
	}
public static Response readUser(String userName){
	String get_url =getURL().getString("get_url");

	Response response =given()
    .pathParam("username", userName)//here name is username
    //and value is userName whose value will be obtained later
	.when()
	.get(get_url);
	return response;
}
public static Response updateUser(String userName,User Payload  ){
	String update_url =getURL().getString("update_url");

	Response response =given()
			.pathParam("username", userName)
	.contentType(ContentType.JSON)
	.accept(ContentType.JSON)
	.body(Payload)
	.when()
	.put(update_url);
	return response;
}
public static Response deleteUser(String userName){
	String delete_url =getURL().getString("delete_url");

	Response response =given()
    .pathParam("username", userName)//here name is username
    //and value is userName whose value will be obtained later
	.when()
	.delete(delete_url);
	return response;
}
	
	
	
}

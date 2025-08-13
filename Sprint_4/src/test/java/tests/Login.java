package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import utils.ConfigReader;

public class Login {
	
	public static String getAuthCode(String username, String password) {
		
		RestAssured.baseURI = ConfigReader.getProperty("baseURI");
		
		String response=given()
				.formParam("username", username)
				.formParam("password", password)
				.when().log().all()
				.post("/OAuthRestApi/webapi/auth/login")
				.asString();
		
		return response;
		
		
	}
	
	@Test(dataProvider="LoginData")
	public static void loginTest(String username, String password) {
		
		String response=Login.getAuthCode(username, password);
		System.out.println(response);
		
		JsonPath jsonPath=new JsonPath(response);
		String authCode=jsonPath.getString("auth_code");
		
		Assert.assertNotNull(authCode, "The auth_code should be present in the response but was null.");
		
	}
	
	@DataProvider(name="LoginData")
	public Object getData() {
			
		return new Object[][] {{"user1","pass123"},{"user1","pass456"},{"user2","pass123"}};
	
	}
}


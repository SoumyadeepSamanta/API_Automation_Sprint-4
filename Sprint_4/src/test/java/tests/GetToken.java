package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import utils.ConfigReader;

public class GetToken {
	
	public static String returnToken(String username, String password) {
		
		String response=Login.getAuthCode(username, password);
		JsonPath jsonPath=new JsonPath(response);
		String authCode=jsonPath.getString("auth_code");
		
		RestAssured.baseURI = ConfigReader.getProperty("baseURI");
		
		String accessToken=given()
				.formParam("auth_code", authCode)
				.when().log().all()
				.post("/OAuthRestApi/webapi/auth/token")
				.asString();
		
		return accessToken;
		
	}
	
	@Test(dataProvider="AuthData")
	public static void getToken(String username, String password) {
		
		String accessToken=GetToken.returnToken(username, password);
		JsonPath jsonPath=new JsonPath(accessToken);
		String at=jsonPath.getString("access_token");
		
		System.out.println(at);
		
		Assert.assertNotNull(at, "The auth_token should be present in the response but was null.");
		
	}
	
	@DataProvider(name="AuthData")
	public Object getData() {
			
		return new Object[][] {{"user1","pass123"}};
	
	}

}

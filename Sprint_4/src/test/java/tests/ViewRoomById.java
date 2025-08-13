package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import utils.ConfigReader;

public class ViewRoomById {
	
	@Test(dataProvider="RoomData")
	public static void viewRoomById(int roomId) {
		
		RestAssured.baseURI = ConfigReader.getProperty("baseURI");
		String accessToken=GetToken.returnToken("user1", "pass123");
		String room = given()
			    .queryParam("access_token", accessToken)
			    .formParam("roomId", roomId)
			    .header("Accept", "application/json")
			    .when().log().all()
			    .get("/HotelAPI/RoomService/viewRoomById/")
			    .asString();
		
		System.out.println(room);
		
		Assert.assertNotNull(room);


	}
	
	@DataProvider(name="RoomData")
	public Object getData() {
			
		return new Object[][] {{101},{109},{11}};
	
	}

}

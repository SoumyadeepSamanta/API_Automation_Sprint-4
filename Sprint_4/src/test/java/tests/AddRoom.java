package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import utils.ConfigReader;

public class AddRoom {
	
	@Test(dataProvider="AddRoomData")
	public static void addRoom(int roomId, String hotelId, String roomType, String roomStatus, double roomPrice ) {
		
		String accessToken = GetToken.returnToken("user1", "pass123");
		
		RestAssured.baseURI = ConfigReader.getProperty("baseURI");
		
		String response=given()
				.queryParam("access_token", accessToken)
				.formParam("roomId", roomId)
				.formParam("hotelId", hotelId)
				.formParam("roomType", roomType)
				.formParam("roomStatus", roomStatus)
				.formParam("roomPrice", roomPrice)
				.when().log().all()
				.post("/HotelAPI/RoomService/addRoom")
				.asString();
		
		System.out.println(response);
		
		Assert.assertNotNull(response,"Response is not null");
		Assert.assertNotNull(response.contains(String.valueOf(roomId)), "Room Id is present");
		
	}
	
	@DataProvider(name = "AddRoomData")
    public Object[][] getData() {
        return new Object[][] {
            { 11, "1001a", "SINGLE", "AVAILABLE", 20000.0 }
        };
    }

}

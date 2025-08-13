package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import utils.ConfigReader;

public class DeleteRoom {
	
	@Test(dataProvider="DeleteRoomData")
	public static void deleteRoom(int roomId) {
		
		String accessToken = GetToken.returnToken("user1", "pass123");
		
		RestAssured.baseURI = ConfigReader.getProperty("baseURI");
		
		String response=given()
				.queryParam("access_token", accessToken)
				.formParam("roomId", roomId)
				.when().log().all()
				.delete("/HotelAPI/RoomService/deleteRoomById")
				.asString();
		
		System.out.println(response);
		
		Assert.assertNotNull(response,"Response is not null");
		Assert.assertFalse(response.contains(String.valueOf(roomId)));
	}
	
	@DataProvider(name = "DeleteRoomData")
    public Object[][] getData() {
        return new Object[][] {
            { 101 },{99}
        };
    }

}

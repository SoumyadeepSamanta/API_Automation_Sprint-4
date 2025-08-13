package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import utils.ConfigReader;

public class UpdatePrice {
	
	@Test(dataProvider="UpdatePriceData")
	public static void updatePrice(int roomId, double roomPrice) {
		
		String accessToken = GetToken.returnToken("user1", "pass123");
		
		RestAssured.baseURI = ConfigReader.getProperty("baseURI");
		
		String response=given()
				.queryParam("access_token", accessToken)
				.formParam("roomId", roomId)
				.formParam("roomPrice", roomPrice)
				.when().log().all()
				.put("/HotelAPI/RoomService/updateRoomPrice")
				.asString();
		
		System.out.println(response);
		
		Assert.assertNotNull(response,"Response is not null");
	}
	
	@DataProvider(name = "UpdatePriceData")
    public Object[][] getData() {
        return new Object[][] {
            { 101,  15000.0 },{999, 2030.5}
        };
    }

}

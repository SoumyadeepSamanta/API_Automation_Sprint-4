package tests;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import pojo.Room;
import utils.ConfigReader;

public class ViewRooms {
	
	@Test(dataProvider="RoomsData")
	public static void viewRooms(String username, String password) {
		
		RestAssured.baseURI = ConfigReader.getProperty("baseURI");
		String accessToken=GetToken.returnToken(username, password);
		Room[] rooms = given()
			    .queryParam("access_token", accessToken)
			    .accept("application/json")
			    .when().log().all()
			    .get("/HotelAPI/RoomService/viewRoomList")
			    .as(Room[].class);
		System.out.println();
		
		Assert.assertNotNull(rooms);

			for (Room r : rooms) {
			    System.out.println(r.getRoomId());
			    System.out.println(r.getHotelId());
			    System.out.println(r.getRoomType());
			    System.out.println(r.getRoomStatus());
			    System.out.println(r.getRoomPrice());
			    System.out.println();
			}

	}
	
	@DataProvider(name="RoomsData")
	public Object getData() {
			
		return new Object[][] {{"user1","pass123"}};
	
	}

}

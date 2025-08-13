package tests;

import static io.restassured.RestAssured.given;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;
import pojo.Room;
import utils.ConfigReader;

public class ViewRoomType {
	
    @Test(dataProvider = "RoomData")
    public static void viewRoomByType(String username, String password, String roomType) {
		
    	RestAssured.baseURI = ConfigReader.getProperty("baseURI");
        String accessToken = GetToken.returnToken(username, password);

        // Expecting a list of Room objects
        List<Room> rooms = given()
            .queryParam("access_token", accessToken)
            .queryParam("roomType", roomType)
            .accept("application/json")
            .when().log().all()
            .get("/HotelAPI/RoomService/viewRoomByType")
            .as(new TypeRef<List<Room>>() {});  // Handle array response

        Assert.assertFalse(rooms.isEmpty(), "No rooms returned from API");

        for (Room room : rooms) {
            System.out.println(room.getRoomId());
            System.out.println(room.getHotelId());
            System.out.println(room.getRoomType());
            System.out.println(room.getRoomStatus());
            System.out.println(room.getRoomPrice());
            System.out.println();
        }
    }
	
    @DataProvider(name = "RoomData")
    public Object[][] getData() {
        return new Object[][] {
            { "user1", "pass123", "SINGLE" },
            { "user1", "pass123", "Triple" }
        };
    }
}

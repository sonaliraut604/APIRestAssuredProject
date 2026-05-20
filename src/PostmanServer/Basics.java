package PostmanServer;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import Files.Payload;
import Files.ReusableMethod;

public class Basics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//	Given When Then
		
		//given- all the input details
		// when -submit the API =resource,http
		//Then-validate the response
//		Add place--update place with new Addressed--get place to validate if new addresedd in response
  //    convert this file into string---content of file convert into byte--byte data to string
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		 String response=given().log().all().queryParam("key", "qaclick123").header("Content-Tye","application/json")
		.body(Payload.addPlace()).when().post("maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.header("Server","Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		System.out.println(response);
		
		JsonPath js=new JsonPath(response);
		String placeId=js.getString("place_id");
		System.out.println(placeId);
	
		//update place-put
		
		String newaddressed="summer walk,india";
		
		given().log().all().queryParam("key", "qaclick123").header("Content-Tye","application/json")
		.body("{\r\n"
				+ "\r\n"
				+ "    \"place_id\": \""+placeId+"\",\r\n"
				+ "    \"address\": \""+newaddressed+"\",\r\n"
				+ "    \"key\": \"qaclick123\"\r\n"
				+ "}").
		 when().put("maps/api/place/put/json")
		.then().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated"));
		
		//get-to retrive the data from
		
		String getresponsecode= given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeId)
		.when().get("maps/api/place/get/json")
		.then().assertThat().log().all().statusCode(200).extract().response().asString();
		
		JsonPath js1=ReusableMethod.rawjson(getresponsecode);
		
		String actauladdress=js1.getString("address");
		System.out.println(actauladdress);
		Assert.assertEquals(actauladdress, newaddressed);
		
	}

}

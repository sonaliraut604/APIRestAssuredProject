package SerializeMethod;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.util.ArrayList;

public class Serialize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AddPlace ad=new AddPlace();
		ad.setAccuracy(50);
		ad.setName("Frontline house");
		ad.setPhone_number("(+91) 983 893 3937");
		ad.setAddress("29, side layout, cohen 09");
		ad.setWebsite("https://rahulshettyacademy.com");
		ad.setLanguage("rench-IN");
		
		ArrayList<String>mylist=new ArrayList<String>();
		mylist.add("shoe park");
		mylist.add("shop");
		
		ad.setTypes(mylist);
		
		Location l=new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		
	    ad.setLocation(l);
			
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		String responseString=given().log().all().queryParam("key","qaclick123")
		.body(ad)
		.when().post("/maps/api/place/add/json")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println(responseString);
	}

}

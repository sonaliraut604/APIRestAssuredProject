package SerializeMethod;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;

public class SpecBuilderSpec {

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
		
		RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123")
		.setContentType(ContentType.JSON).build();
		
        ResponseSpecification responsesp=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
			

		RequestSpecification responseString=given().spec(req)
		.body(ad);
		
		Response response=responseString.when().post("/maps/api/place/add/json")
		.then().log().all().spec(responsesp).extract().response();
		
		String newresponse=response.asString();
		System.out.println(newresponse);
	}

}

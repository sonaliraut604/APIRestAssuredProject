package Files;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class DynamicJson {

	
   @Test(dataProvider="addbook")
   
	public void Addbook(String isbn, String aisle)
	{
		RestAssured.baseURI="http://216.10.245.166";
        String response1=given().log().all().header("Content-Type","application/json")
        .body(Payload.Addbook(isbn,aisle))
        .when().post("Library/Addbook.php").then().log().all().assertThat().statusCode(200).extract()
        .response().asString();
        
        JsonPath JS=ReusableMethod.rawjson(response1);
        String id=JS.get("ID");
        System.out.println(id);
        
        //delete book api
	}
        
   @DataProvider(name="addbook")
   
   public Object[][] getdata()
   {
	   Object[][] data= {{"qwer","1234"},{"tyui","5678"},{"fghj","8907"}};
   return data;
   }
    	
      
        
        
        
	
}

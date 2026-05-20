package PostmanServer;

import org.testng.Assert;
import org.testng.annotations.Test;

import Files.Payload;
import io.restassured.path.json.JsonPath;

public class Sumvalidation {

	@Test
	public void sumofcourses()
	{
		int sum=0;
		JsonPath js=new JsonPath(Payload.courseprice());
		int count1=js.getInt("Courses.size()");
		
		for(int i=0;i<count1;i++)
		{
			int price=js.getInt("courses["+i+"].price");
			int copiescount=js.getInt("courses["+i+"].copies");
			System.out.println(price);
			int amount=price*copiescount;
			System.out.println(amount);
			sum=sum+amount;
		}
		System.out.println(sum);
		
		int purchaseamountnew=js.getInt("dashboard.purchaseAmout");
		Assert.assertEquals(sum, purchaseamountnew);
	}

}

package PostmanServer;

import Files.Payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonPath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		JsonPath js=new JsonPath(Payload.courseprice());
		
		//print the no of courses
		
		int count=js.getInt("Courses.size()");
		System.out.println(count);
		
		//print purchase amount
		int amount=js.getInt("dashboard.purchaseAmout");
		System.out.println(amount);
		
		//title of the first course
		String firstname=js.get("Courses[0].title");
		System.out.println("firstname is "+firstname);
		
		//print all courses and prices
		
		for(int i=0;i<count;i++)
		{
			String coursenames=js.get("Courses["+i+"].title");
			System.out.println(js.get("Courses["+i+"].price").toString());
			System.out.println(coursenames);
		}
		
		//Print no of rpa sold by RPA
		
		for(int i=0;i<count;i++)
		{
			String soldname=js.get("Courses["+i+"].title");
			if(soldname.equalsIgnoreCase("cypress"))
			{
				int copiesname=js.get("Courses["+i+"].copies");
				System.out.println(copiesname);
				break;
			}
			
			
		}
		
		//verify all the prices matches with purchase amount
	
	}

}

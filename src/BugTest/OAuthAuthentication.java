package BugTest;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import POJOClass.GetCourse;
import POJOClass.WebAutomation;
import POJOClass.api;
import io.restassured.path.json.JsonPath;

public class OAuthAuthentication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		String[] courseTitle= {"Selenium Webdriver Java","Cypress","Protractor"};
		
		String response=given().log().all()
		.formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type","client_credentials")
		.formParam("scope", "trust")
		.when().log().all().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		
		System.out.println(response);
		
		JsonPath js=new JsonPath(response);
		String token=js.getString("access_token");
//		System.out.println(token);
	
		
		//get the token
		
		GetCourse Gc=given().log().all()
		.queryParam("access_token", token)
		.when().log().all().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);
		
		System.out.println(Gc);
		
		System.out.println(Gc.getLinkedIn());
		System.out.println(Gc.getInstructor());
		System.out.println(Gc.getCourses().getApi().get(1).getCourseTitle());
		
		
		
		List<api> apicourses=Gc.getCourses().getApi();
		
		for(int i=0;i<apicourses.size();i++)
		{
			if(apicourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
			{
			   System.out.println(apicourses.get(i).getPrice());
			}
		}
		
		
		//get the courseName of webautomation
		ArrayList<String> arr=new ArrayList<String>();
		
		List<WebAutomation> webauto=Gc.getCourses().getWebAutomation();
		
		for(int i=0;i<webauto.size();i++)
		{
			arr.add(webauto.get(i).getcourseTitle());
		}
		
		//convert array into arraylist
		
		List<String>expected=Arrays.asList(courseTitle);
		
		Assert.assertTrue(arr.equals(expected));
	}

}

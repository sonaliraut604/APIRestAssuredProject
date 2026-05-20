package BugTest;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class CreateBug {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RestAssured.baseURI= "https://sonaliraut51298.atlassian.net";
		
		String createResponsecode=given().header("Content-Type","application/json")
		.header("Authorization","Basic c29uYWxpcmF1dDUxMjk4QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBMNW82bVpYSzd5LWRLT190R3BhamJPTWsxbUlQejNzTS1Rc0Qtc29YLVRIWWhXLWJ4VFRXa0wyQmpRR3V5X1RqWWNGdXN5VlVWeko0QmxvTjI1Rmh5U0hlR2dKNmpoMzgzMkNBSHctalgzcmdqbExJaThxNTdPNzU5YVVLbEl6M2tQdGJUTlB6WnVCNnp4RkRMaVZqdFVlMlpQa0VReDVOZHZLS1VtWkRMdjQ9ODEyOTU2NEM=")
		.body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "       \"project\":\r\n"
				+ "       {\r\n"
				+ "          \"key\": \"SCRUM\"\r\n"
				+ "       },\r\n"
				+ "       \"summary\": \"CLR is not working for rest assured-automation.\",\r\n"
				+ "       \"issuetype\": {\r\n"
				+ "          \"name\": \"Bug\"\r\n"
				+ "       }\r\n"
				+ "   }\r\n"
				+ "}")
		.log().all()
		.when().post("rest/api/3/issue").then().log().all().assertThat().statusCode(201)
		.extract().response().asString();
		
		JsonPath js=new JsonPath(createResponsecode);
		String issueid=js.getString("id");
		System.out.println(issueid);
	
		
		//add attachment
		
		given().log().all().header("X-Atlassian-Token","no-check").pathParam("key", issueid)
		.header("Authorization","Basic c29uYWxpcmF1dDUxMjk4QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBMNW82bVpYSzd5LWRLT190R3BhamJPTWsxbUlQejNzTS1Rc0Qtc29YLVRIWWhXLWJ4VFRXa0wyQmpRR3V5X1RqWWNGdXN5VlVWeko0QmxvTjI1Rmh5U0hlR2dKNmpoMzgzMkNBSHctalgzcmdqbExJaThxNTdPNzU5YVVLbEl6M2tQdGJUTlB6WnVCNnp4RkRMaVZqdFVlMlpQa0VReDVOZHZLS1VtWkRMdjQ9ODEyOTU2NEM=")
        .multiPart("file",new File("C:\\Users\\SONRAUT\\Downloads\\Screenshot 2025-06-14 164334.png")).log().all()
        .post("rest/api/3/issue/{key}/attachments").then().log().all().assertThat().statusCode(200);
        
		
		// get the data
		
//		String getid=given().log().all().pathParam("key", issueid)
//	   .header("Authorization","Basic c29uYWxpcmF1dDUxMjk4QGdtYWlsLmNvbTpBVEFUVDN4RmZHRjBMNW82bVpYSzd5LWRLT190R3BhamJPTWsxbUlQejNzTS1Rc0Qtc29YLVRIWWhXLWJ4VFRXa0wyQmpRR3V5X1RqWWNGdXN5VlVWeko0QmxvTjI1Rmh5U0hlR2dKNmpoMzgzMkNBSHctalgzcmdqbExJaThxNTdPNzU5YVVLbEl6M2tQdGJUTlB6WnVCNnp4RkRMaVZqdFVlMlpQa0VReDVOZHZLS1VtWkRMdjQ9ODEyOTU2NEM=")
//		.when().get("rest/api/3/issue/{key}").then().log().all().assertThat().statusCode(200)
//		.extract().response().asString();
//		
//		JsonPath jsget=new JsonPath(getid);
//		jsget.getString(getid);
//		System.out.println(jsget);
		
		
		
	}

}

package Files;

import io.restassured.path.json.JsonPath;

public class ReusableMethod {

//	public static JsonPath rawjson(String response)
//	{
//		JsonPath js1=new JsonPath(response);
//		return js1;
//	}

	public static JsonPath rawjson(String response) {
		JsonPath js1=new JsonPath(response);
		return js1;
	}
}

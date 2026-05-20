package Files;

public class Payload {

	public static String addPlace()
	{
		return "{\r\n"
				+ "\"location\": {\r\n"
				+ "   \"lat\" : -38.383494,\r\n"
				+ "    \"lng\" : 33.427362\r\n"
				+ " },\r\n"
				+ " \"accuracy\" : 50,\r\n"
				+ " \"name\" : \"Rahul shetty Academy\",\r\n"
				+ " \"phone_number\" : \"(+91)  983 893 3937\",\r\n"
				+ " \"address\" : \"29, side layout, cohen 09\",\r\n"
				+ " \"types\":  [\r\n"
				+ "      \"shoe park\",\r\n"
				+ "      \"shop\"\r\n"
				+ "    ],\r\n"
				+ "    \"website\" : \"http://google.com\",\r\n"
				+ "   \"language\" : \"French-IN\"\r\n"
				+ "}";
	}
	
	public static String courseprice()
	{
		
		return "{\r\n"
				+ "  \"dashboard\": {\r\n"
				+ "    \"purchaseAmout\": 900,\r\n"
				+ "    \"website\": \"rahulshettyacademy.com\"\r\n"
				+ "  },\r\n"
				+ "  \"Courses\": [\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"Selenium python\",\r\n"
				+ "      \"price\": 50,\r\n"
				+ "      \"copies\": 6\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"cypress\",\r\n"
				+ "      \"price\": 40,\r\n"
				+ "      \"copies\": 4\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"RPA\",\r\n"
				+ "      \"price\": 45,\r\n"
				+ "      \"copies\": 10\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"Appium\",\r\n"
				+ "      \"price\": 70,\r\n"
				+ "      \"copies\": 5\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";
	}
	

	public static String Addbook(String isbn, String aisle) {
		// TODO Auto-generated method stub
		return "{\r\n"
		+ "\r\n"
		+ "\"name\":\"Learn Appium Automation with Java\",\r\n"
		+ "\"isbn\":\""+isbn+"\",\r\n"
		+ "\"aisle\":\""+aisle+"\",\r\n"
		+ "\"author\":\"John foe\"\r\n"
		+ "}\r\n"
		+ "}";

	}
}

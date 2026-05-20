package EcommerceSite;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class LoginEcom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
		.setContentType(ContentType.JSON).build();
		
		PojoLogin pg=new PojoLogin();
		pg.setuseremail("asd@123gmail.com");
		pg.setuserPassword("Asdfgh@123");
		
      	RequestSpecification requestbody=given().relaxedHTTPSValidation().log().all().spec(req).body(pg);
      	
      	Loginresponse loginresponse=requestbody.when().post("api/ecom/auth/login")
      	.then().log().all().extract().response().as(Loginresponse.class);
      	
      	String token=loginresponse.getToken();
      	System.out.println(loginresponse.getToken());
      	
      	String userid=loginresponse.getUserId();
      	System.out.println(loginresponse.getUserId());
      	
		//Add the Product
      	
      	RequestSpecification addproductreq=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
      	.addHeader("Authorization", token).build();
      	
      	RequestSpecification reqaddproduct=given().log().all().spec(addproductreq).param("productName", "Laptop")
      	.param("productAddedBy", userid).param("productCategory", "fashion")
      	.param("productSubCategory", "shirts").param("productPrice", "11500")
      	.param("productDescription", "Lenovo").param("productFor", "men")
      	.multiPart("ProductImage", new File("C:\\Users\\SONRAUT\\Downloads\\newImage.png"));
      	
      	String addproduct=reqaddproduct.when().post("api/ecom/product/add-product")
      	.then().log().all().extract().response().asString();
      	
      	JsonPath path=new JsonPath(addproduct);
      	String proid=path.get("productId");
      	
     //create order
      	
      	RequestSpecification newspec=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
      	.addHeader("Authorization", token).setContentType(ContentType.JSON).build();
      	
      
      	OrderDetails details=new OrderDetails();
      	details.setCountry("india");
      	details.setProductOrderId(proid);
      	
      	List<OrderDetails> OrderDetails=new ArrayList<OrderDetails>();
      	OrderDetails.add(details);
      	
      	Orders ord=new Orders();
      	ord.setOrders(OrderDetails);
      	
    	
      	
      	RequestSpecification createorder=given().log().all().spec(newspec).body(ord);
      	
      	String responseproduct=createorder.when().post("api/ecom/order/create-order").then().log().all()
      	.extract().response().asString();
      	
      	System.out.println(responseproduct);
      	
		//delete product
      	
    	RequestSpecification deleteproduct=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
    	      	.addHeader("Authorization", token).setContentType(ContentType.JSON).build();
      	
      	
    	RequestSpecification deletespec=given().log().all().spec(deleteproduct).pathParam("productId", proid);
    	
    	String newspac=deletespec.when().delete("api/ecom/order/delete-product/{productId}")
  
      	 .then().log().all().extract().response().asString();
    	

      	JsonPath js1=new JsonPath(newspac);
      	
      	Assert.assertEquals("product deleted sucessfully", js1.get("message"));
      
    	
		
	}

}

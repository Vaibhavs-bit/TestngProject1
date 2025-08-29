package RestAssured;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.Headers;
import io.restassured.response.Response;

public class Header {

//	@Test
//	public void headers()
//	{
//		Response res=given()
//				
//				.when()
//				.get("https://www.google.com/");
//		        //.then()
//		        String Head =res.getHeader("Content-Type");
//		        System.out.println("Content-Type:"+Head);
//		        
//		
//	}
//
	@Test
	public void head()
	{
		Response res=given()
				
				.when()
				.get("https://www.google.com/");
		        //.then()
		        Headers Headervalue =res.getHeaders();
		        for(io.restassured.http.Header hd:Headervalue)
		        {
		        	System.out.println("|"+hd.getName()+":|"+hd.getValue()+"|");
		        	System.out.println("----------------------------------------");
		        }
		        	}
//	@Test
//	public void logallheaders()
//	{
//		         given()
//				.when()
//				.get("https://www.google.com/")
//		        .then()
//		        .statusCode(200)
//		        .log().headers();
////		        .log().body()
////		        .log().cookies();	 
//	}
	}

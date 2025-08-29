package RestAssured;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;

import java.util.Map;
public class Queryparameter 
{
////@Test
//// public void Quryparamerer()
////{
////	//https://reqres.in/api/users?page=2
////	//https://www.google.com/?zx=1755771042085&no_sw_cr=1
////	given()
////	.pathParam("mypath","users")
////	.queryParam("page",2)
////	.when()
////	.get("https://reqres.in/api/{mypath}")
////	.then()
////	.statusCode(200)
////    .log().all();	
////	
////}
//@Test(priority=2)
//public void cokkies()
//{
//	
//	//https://www.google.com/
//	given()
//	.when()
//	.get("https://www.google.com/")
//	.then()
//	.cookies("AEC","AVh_V2jD9MmWyzXaW1Y-7HN3vbcr_bDXsUxxZwSsQAf93OaB8ODeL53Mq8s")
//	.statusCode(200)
//    .log().all();
//	
//}
//@Test(priority=1)
//public void Singlke()
//{
//	
//	//https://www.google.com/
//	Response res=given()
//	.when()
//	.get("https://www.google.com/");
//	String Cookiesvalue = res.getCookie("AEC");
//	System.out.println("Cokkies are _____***"+Cookiesvalue);
//	
//}
@Test(priority=1)
public void multiple()
{
	
	//https://www.google.com/
	Response res=given()
	.when()
	.get("https://www.google.com/");
	Map<String,String> Cookiesvalue = res.getCookies();
	for(String K:Cookiesvalue.keySet())
	{
	System.out.println(K+""+Cookiesvalue);	
	System.out.println("-------------------------------------------------------------------------");	
	}
}
}


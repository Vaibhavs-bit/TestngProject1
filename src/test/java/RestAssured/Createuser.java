package RestAssured;
import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;
import java.util.HashMap;

import org.testng.annotations.Test;
public class Createuser 
{
	String id;
@Test
public void createuser()
{
	HashMap data= new HashMap();
	data.put("name", "vaibhav");
	
	id=given()
	.contentType("application/json")
	.body(data)
	.when()
	.post("https://api.restful-api.dev/objects")
	.then()
	.log().all()
	.statusCode(200)
	.extract().jsonPath().getString(id);
	
}
}

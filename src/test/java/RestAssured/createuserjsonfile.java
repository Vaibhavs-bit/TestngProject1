package RestAssured;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

public class createuserjsonfile 
{
@Test
public void usingjsonfile() throws FileNotFoundException
{
	File f=new File(".\\Body.json");
	FileReader rd=new FileReader(f);
	JSONTokener Jt=new JSONTokener(rd);
    JSONObject data=new JSONObject(Jt);
    given()
	.contentType("application/json")
	.body(data.toString())
	.when()
	.post("https://api.restful-api.dev/objects")
	.then()
	.statusCode(200)
    .log().all();

	
}
}

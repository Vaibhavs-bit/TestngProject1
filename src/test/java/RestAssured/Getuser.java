package RestAssured;

import org.testng.annotations.Test;

import com.aventstack.extentreports.model.Log;

import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Getuser 
{
@Test
public void getuser()
{
  given()
  
  .when()
  .get("https://demoapps.Qspiders.com/practice/93528?pages=5&page=2")
  .then()
  .statusCode(200)
  .log().all();
}
}

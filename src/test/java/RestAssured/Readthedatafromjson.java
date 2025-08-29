package RestAssured;
import static io.restassured.RestAssured.*;
import static io.restassured.RestAssured.given;

import java.util.Iterator;

import org.json.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.http.Headers;
import io.restassured.response.Response;
public class Readthedatafromjson 
{
@Test
public void Objectjson()
{
             Response Res=given()//return Object type data 
            .contentType(ContentType.JSON)
             .when()
             .get("http://localhost:3000/store");
              JSONObject jo=new JSONObject(Res.toString());//Create the JSONObject Class
              
              
              for (int i=0; i<=jo.getJSONArray("book").length(); i++) 
              {
				String bookmart=jo.getJSONArray("book").getJSONObject(i).get("title").toString();
			  }
              
              System.out.println("bookmart");
             
             
        
}

}

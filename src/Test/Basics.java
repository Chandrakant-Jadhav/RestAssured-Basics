package Test;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.Assert;

import files.payload;
public class Basics {

	public static void main(String[] args) throws IOException {
	
		//validate if Add Place API is working as expected 
		
		//given - All input details
		// When - Submit the API - resource,http methods 
		// Then - Validate the response
		//content of the file to string--> Content of file can Convert into Byte-> Byte data to String. 
		
		RestAssured.baseURI="https://rahulshettyacademy.com/";
	    String response= given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
	    .body(payload.AddPlace()).when().post("maps/api/place/add/json")
	    //--------------For paasing a Json File path as a payload-------------------
	    //.body(new String(Files.readAllBytes(Paths.get("//Json file path")))).when().post("maps/api/place/add/json")
	    
	    .then().assertThat().statusCode(200).body("scope", equalTo("APP"))
        .header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
	    
	    
	    //Add place -> Update Place with New Address -> Get Place to validate if New address is present in response
	    
	    System.out.println(response);
	    
	    JsonPath js=new JsonPath(response); //For parsing Json
	    
	    String placeId= js.getString("place_id");
	    
	    System.out.println(placeId);
	    
	    //Update Place 
	    String newAddress = "Chandu Jadhav";
	    
	    given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
	    .body("{\r\n"
	    		+ "\"place_id\":\""+placeId+"\",\r\n"
	    		+ "\"address\":\""+newAddress+"\",\r\n"
	    		+ "\"key\":\"qaclick123\"\r\n"
	    		+ "}").
	    
	    when().put("maps/api/place/update/json")
	    .then().assertThat().log().all().statusCode(200).body("msg", equalTo ("Address successfully updated"));
	    
	    //Get Place 
	    
	    String getPlaceReponse= given().log().all().queryParam("key", "qaclick123")
	    .queryParam("place_id", placeId)
	    .when().get("maps/api/place/get/json")
	    .then().assertThat().log().all().statusCode(200).extract().response().asString();
	    
	    JsonPath js1=new JsonPath(getPlaceReponse);
	    String actualAddress = js1.getString("address");
	    System.out.println(actualAddress);
	    
	    //Cucumber Junit, TestNG
	   Assert.assertEquals(actualAddress, newAddress);
	      
	}

}



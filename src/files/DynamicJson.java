package files;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJson {
	
	@Test(dataProvider="BooksData")
	public void addBook(String isbn, String aisle)
	{
		RestAssured.baseURI="http://216.10.245.166";
		String response = given().header("Content-Type", "application/json").
		body(payload.Addbook("adfsfs","6464")).
		when()
		.post("/Library/Addbook.php")
		.then().assertThat().statusCode(200)
		.extract().response().asString();
		
		JsonPath js= ReUsableMethods.rawToJson(response);
		String id=js.get("ID");
		System.out.println(id);
		
		//deletebook
		
	}
	@DataProvider(name="BooksData")
	public Object[][] getData()
	{
		//array=Collection of elements
		//Multidimentional array=collection of arrays
		return new Object[][]{{"dfjsdhfkushd","34245345"}, {"dfjskushd","5345"}, {"adwaqdaw","3235"}};
	}

}

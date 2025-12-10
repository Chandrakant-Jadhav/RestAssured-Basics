package files;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class BugTest {

	public static void main(String[] args) {
		
		RestAssured.baseURI="https://chandrakantjadhavqa.atlassian.net/";
		String createIsssueResponse = given()
		.header("Content-Type", "application/json")
		.header("Authorization", "Basic Y2hhbmRyYWthbnRqYWRoYXYucWFAZ21haWwuY29tOkFUQVRUM3hGZkdGMEFiN0k5amdHYTFzQURscTUwb2pXempYVElrbFExQWRXdFBvTzdLYS16WUpNaTdxSXlYNkdjNDNrak9QUWxaVGxiSENkMWIzSE95RHZyakM2dlBoSDl4Mnp5cnlPVUVPZnhySkZMUFVoNThuSEVpYWtKcVFmcnJvaS1JNmRuRzdSSWZpLWt2SC1qV1l2SEdjVzl2aVhfZTQyQmNVeWpOd2dSTlF0a1VUWUpLOD1COUI0Q0VBOA==")
        .body("{\r\n"
        		+ "    \"fields\": {\r\n"
        		+ "       \"project\":\r\n"
        		+ "       {\r\n"
        		+ "          \"key\": \"CJJIR\"\r\n"
        		+ "       },\r\n"
        		+ "       \"summary\": \"Website item are not working - automation with attchemnt 02\",\r\n"
        		+ "       \"issuetype\": {\r\n"
        		+ "          \"name\": \"Bug\"\r\n"
        		+ "       }\r\n"
        		+ "   }\r\n"
        		+ "}")
        .log().all()
		.post("rest/api/3/issue").then().log().all().assertThat().statusCode(201)
		.extract().response().asString();
		
		JsonPath js=new JsonPath(createIsssueResponse);
		String issueId = js.getString("id");
		System.out.println(issueId);
		
		//Add Attachment
		given()
		.pathParam("key", issueId)
		.header("X-Atlassian-Token","no-check")
		.header("Authorization", "Basic Y2hhbmRyYWthbnRqYWRoYXYucWFAZ21haWwuY29tOkFUQVRUM3hGZkdGMEFiN0k5amdHYTFzQURscTUwb2pXempYVElrbFExQWRXdFBvTzdLYS16WUpNaTdxSXlYNkdjNDNrak9QUWxaVGxiSENkMWIzSE95RHZyakM2dlBoSDl4Mnp5cnlPVUVPZnhySkZMUFVoNThuSEVpYWtKcVFmcnJvaS1JNmRuRzdSSWZpLWt2SC1qV1l2SEdjVzl2aVhfZTQyQmNVeWpOd2dSTlF0a1VUWUpLOD1COUI0Q0VBOA==")
		.multiPart("file", new File("C:\\\\Users\\\\Abcom\\\\Downloads\\\\Android-16.0 (2).png")).log().all()
		.post("rest/api/3/issue/{key}/attachments").then().log().all().statusCode(200);
		
	}

}

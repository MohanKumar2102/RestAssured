import io.restassured.path.json.JsonPath;
import pojo.GetCourse;
import pojo.WebAutomation;

import java.util.List;

import static io.restassured.RestAssured.given;

public class oAuthTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	String[] courseTitles = {"Selenium Webdriver Java","Cypress","Protractor"};
		
	String response = 	given()
		.formParams("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParams("client_secret","erZOWM9g3UtwNRj340YYaK_W")
		.formParams("grant_type","client_credentials")
		.formParams("scope","trust")
		.when().log().all()
		.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
	
	System.out.println(response);
	JsonPath jsonPath = new JsonPath(response);
	String accessToken = jsonPath.getString("access_token");
	
	GetCourse gc = given().queryParams("access_token",accessToken).when().log().all()
			.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourse.class);

		System.out.println(gc.getLinkedIn());

//	String res2 = given().queryParams("access_token",accessToken).when().log().all()
//			.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").then().extract().response().asString();
//
//		System.out.println(res2);

		List<WebAutomation> webAutomationCourses = gc.getCourses().getWebAutomation();
		webAutomationCourses.forEach(course ->	System.out.println(course.getCourseTitle()));
	
	
	
	
	
	
	
	
		
		
	}

}

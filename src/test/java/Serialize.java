import io.restassured.RestAssured;
import pojo.AddPlace;

import static io.restassured.RestAssured.given;

public class Serialize {
    public static void main(String[] args) {
        AddPlace p = new AddPlace();
        p.setAccuracy(50);
        p.setAddress("29, side layout, cohen 09");
        p.setLanguage("French-IN");
        p.setName("Frontline house");
        p.setPhone_number("(+91) 983 893 3937");
        p.setWebsite("http://google.com");
        java.util.List<String> types = new java.util.ArrayList<String>();
        types.add("shoe park");
        types.add("shop");
        p.setTypes(types);
        pojo.Location l = new pojo.Location();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        String response = given().log().all().queryParam("key","qaclick123").body(p)
                .when().post("maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();
    }
}

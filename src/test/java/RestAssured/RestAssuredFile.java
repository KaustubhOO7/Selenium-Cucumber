package RestAssured;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class RestAssuredFile {

    public static void main(String[] args) {

        baseURI = "https://api.onechatcloud.org";
        given().log().all().header("Content-Type","application/json").
                body("{\n" +
                        "    \"email\": \"sharma.kaustubh.05@gmail.com\",\n" +
                        "    \"password\": \"12345\"\n" +
                        "}").when().post("/login").then().log().all().assertThat().statusCode(200);
    }
}

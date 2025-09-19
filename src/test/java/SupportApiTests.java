import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class SupportApiTests {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }
    @Test
    public void testSupportText() {
        Response response = given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        String supportText = response.jsonPath().getString("support.text");
        Assert.assertTrue(supportText.contains("content"), "Support text not as expected!");
    }
}

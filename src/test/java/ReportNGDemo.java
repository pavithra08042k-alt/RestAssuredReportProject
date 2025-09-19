import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class ReportNGDemo {

    @Test
    public void testGetUser() {
        RestAssured.baseURI = "https://reqres.in/api";
        Response response = given().when().get("/users/2").then().extract().response();

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("data.email"), "janet.weaver@reqres.in");
    }
}

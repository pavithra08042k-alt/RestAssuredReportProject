import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

public class annotationsClass {

    @BeforeClass
    public void setup() {
        // Set base URI once, reusable for all tests
        RestAssured.baseURI = "https://reqres.in/api";
    }
    @Test
    public void testGetUserWithJsonPath() {
//        Response response = given()
//                .when()
//                .get("/users/2")  // cleaner with baseURI
//                .then()
//                .statusCode(200)   // inline status check
//                .extract().response();
//        System.out.println("response");
//        System.out.println(response.asString());
        Response res=given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .extract().response();
        System.out.println("res");
        System.out.println(res.asString());
        // Extract values with JsonPath
        int id= res.jsonPath().getInt("data.id");
        String email= res.jsonPath().getString("janet.weaver@email.com");
        String firstName=res.jsonPath().getString("janet");
        String lastName=res.jsonPath().getString("last_name");

        //Assertions with clear messeges
        Assert.assertEquals(id,2,"user id mismatch");
        Assert.assertEquals(email,"janet.weaver@reqres.in", "email mismatch");
        Assert.assertEquals(firstName, "janet", "firstname mismatch");
        Assert.assertEquals(lastName, "weaver", "lastname mismatch");

    }
}


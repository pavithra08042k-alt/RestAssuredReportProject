import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class APIdata {

            @Test
            public void testGetPost() {
                // Base URI
                RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

                // Send GET request
                Response response =
                        given()
                                .when()
                                .get("/posts/1")
                                .then()
                                .statusCode(200) // ✅ Validate status code
                                .body("userId", equalTo(1)) // ✅ Validate JSON field
                                .body("title", notNullValue()) // ✅ Ensure title is not null
                                .extract()
                                .response();

                // Print full response
                System.out.println("Response Body: " + response.getBody().asString());


                // ✅ Additional checks
                String title = response.jsonPath().getString("title");
                Assert.assertTrue(title.length() > 0, "Title should not be empty");
            }

            @Test
            public void testInvalidEndpoint() {
                RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

                Response response =
                        given()
                                .when()
                                .get("/invalidEndpoint")
                                .then()
                                .statusCode(404) // ✅ Validate 404 for wrong endpoint
                                .extract()
                                .response();

                System.out.println("Invalid endpoint response: " + response.getStatusLine());
            }

}



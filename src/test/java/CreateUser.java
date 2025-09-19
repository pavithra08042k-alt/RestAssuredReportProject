import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUser {

    @Test
    public void testGetUser() {

       Response response= given()
                .when()
                .get("https://reqres.in/api/users/2");

        String res=response.asString();
        System.out.println(res);
        JSONObject obj=new JSONObject(res);
        // Navigate into the "data" object
        JSONObject dataObj = obj.getJSONObject("data");
        // Now you can assert
        Assert.assertEquals(dataObj.getString("email"), "janet.weaver@reqres.in");
        Assert.assertEquals(dataObj.getString("first_name"), "Janet");
        Assert.assertEquals(dataObj.getString("last_name"), "Weaver");

    }
   @Test
            public void testResponseBody_Hamcrest() {
                given()
                        .when()
                        .get("https://reqres.in/api/users/2")
                        .then()
                        .statusCode(200)
                        .body("data.id", equalTo(2))                         // validate ID
                        .body("data.email", equalTo("janet.weaver@reqres.in")) // validate email
                        .body("data.first_name", equalTo("Janet"))            // validate first name
                        .body("data.last_name", equalTo("Weaver"));           // validate last name
            }

            @Test
            public void testResponseBody_JsonPath() {
                Response response = given()
                        .when()
                        .get("https://reqres.in/api/users/2");

                // Print full response
                System.out.println("Response: " + response.asString());

                // Extract values using JsonPath
                int id = response.jsonPath().getInt("data.id");
                String email = response.jsonPath().getString("data.email");
                String firstName = response.jsonPath().getString("data.first_name");
                String lastName = response.jsonPath().getString("data.last_name");

                // Assertions
                Assert.assertEquals(response.getStatusCode(), 200);
                Assert.assertEquals(id, 2);
                Assert.assertEquals(email, "janet.weaver@reqres.in");
                Assert.assertEquals(firstName, "Janet");
                Assert.assertEquals(lastName, "Weaver");
            }

    }


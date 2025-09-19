package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class SuitAnnotations {

    @BeforeClass
    public void setup() {
        // Set base URI once for this class
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    public void testGetUser() {
        Response response = given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        response.prettyPrint(); // Print body

        int id = response.jsonPath().getInt("data.id");
        String email = response.jsonPath().getString("data.email");

        Assert.assertEquals(id, 2, "User ID mismatch!");
        Assert.assertEquals(email, "janet.weaver@reqres.in", "Email mismatch!");
    }

    @Test
    public void testListUsers() {
        Response response = given()
                .when()
                .get("/users?page=2")
                .then()
                .statusCode(200)
                .extract().response();

        response.prettyPrint(); // Print body

        int firstUserId = response.jsonPath().getInt("data[0].id");
        Assert.assertTrue(firstUserId > 0, "First user ID should be greater than 0");
    }
}

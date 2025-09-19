package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

import static io.restassured.RestAssured.given;

public class ApiReportGenerator {

    public static void main(String[] args) {
        // Base URI
        RestAssured.baseURI = "https://reqres.in/api";

        // Call the API
        Response response = given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        // Convert response to String
        String responseBody = response.prettyPrint();

        // Generate Report
        String fileName = "API_Report.txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("******** API REPORT ********\n");
            writer.write("Generated At: " + LocalDateTime.now() + "\n\n");

            writer.write("=== API DETAILS ===\n");
            writer.write("Endpoint: https://reqres.in/api/users/2\n");
            writer.write("Status Code: " + response.getStatusCode() + "\n");
            writer.write("Response Time: " + response.getTime() + " ms\n\n");

            writer.write("=== RESPONSE BODY ===\n");
            writer.write(responseBody);
            writer.write("\n***************************\n");

            System.out.println("✅ Report generated: " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

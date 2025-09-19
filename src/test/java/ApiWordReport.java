import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.poi.xwpf.usermodel.*;

import java.io.FileOutputStream;

import static io.restassured.RestAssured.given;

public class ApiWordReport {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://reqres.in/api";

        Response response = given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        String responseBody = response.prettyPrint();

        try (XWPFDocument document = new XWPFDocument()) {
            XWPFParagraph para = document.createParagraph();
            XWPFRun run = para.createRun();
            run.setText("******** API REPORT ********");

            para = document.createParagraph();
            run = para.createRun();
            run.setText("Endpoint: https://reqres.in/api/users/2");

            para = document.createParagraph();
            run = para.createRun();
            run.setText("Status Code: " + response.getStatusCode());

            para = document.createParagraph();
            run = para.createRun();
            run.setText("Response Time: " + response.getTime() + " ms");

            para = document.createParagraph();
            run = para.createRun();
            run.setText("\n=== RESPONSE BODY ===\n");
            run.addCarriageReturn();
            run.setText(responseBody);

            try (FileOutputStream fos = new FileOutputStream("API_WORD_Report.docx")) {
                document.write(fos);
            }

            System.out.println("✅ Word Report generated: API_WORD_Report.docx");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

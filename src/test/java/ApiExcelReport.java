import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

import static io.restassured.RestAssured.given;

public class ApiExcelReport {
    public static void main(String[] args) {
        RestAssured.baseURI = "https://reqres.in/api";

        Response response = given()
                .when()
                .get("/users/2")
                .then()
                .statusCode(200)
                .extract().response();

        String responseBody = response.prettyPrint();

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("API Report");

            int rowNum = 0;
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue("Endpoint");
            row.createCell(1).setCellValue("https://reqres.in/api/users/2");

            row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue("Status Code");
            row.createCell(1).setCellValue(response.getStatusCode());

            row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue("Response Time (ms)");
            row.createCell(1).setCellValue(response.getTime());

            row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue("Response Body");
            row.createCell(1).setCellValue(responseBody);

            try (FileOutputStream fos = new FileOutputStream("API_EXCEL_Report.xlsx")) {
                workbook.write(fos);
            }

            System.out.println("✅ Excel Report generated: API_EXCEL_Report.xlsx");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

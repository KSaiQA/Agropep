package com.testing.pepsico.utils;

import com.testing.pepsico.reporting.ExtentReportManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ResponseBody;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class RestUtilies {
        private static RequestSpecification getRequestSpecificationPost(
                        String endPoint, Object requestPayload, Map<String, String> headers) {
                return RestAssured.given()
                                .log()
                                .all()
                                .baseUri(endPoint)
                                .headers(headers)
                                .accept(ContentType.JSON)
                                .contentType(ContentType.JSON)
                                .body(requestPayload);
        }

        private static RequestSpecification getRequestSpecificationPost(
                        String endPoint, Object requestPayload, Map<String, String> headers,
                        Map<String, String> queryParams) {
                return RestAssured.given()
                                .log()
                                .all()
                                .baseUri(endPoint)
                                .headers(headers)
                                .queryParams(queryParams)
                                .accept(ContentType.JSON)
                                .contentType(ContentType.JSON)
                                .body(requestPayload);
        }

        private static RequestSpecification getRequestSpecificationGet(
                        String endPoint, Map<String, String> headers) {
                return RestAssured.given()
                                .baseUri(endPoint)
                                .headers(headers)
                                .accept(ContentType.JSON)
                                .contentType(ContentType.JSON);
        }

        private static RequestSpecification getRequestSpecificationGet(
                        String endPoint, Map<String, String> headers, Map<String, String> queryParams) {
                return RestAssured.given()
                                .baseUri(endPoint)
                                .headers(headers)
                                .queryParams(queryParams)
                                .accept(ContentType.JSON)
                                .contentType(ContentType.JSON);
        }

        private static RequestSpecification getRequestSpecificationDelete(
                        String endPoint, Map<String, String> headers) {
                return RestAssured.given()
                                .baseUri(endPoint)
                                .headers(headers)
                                .accept(ContentType.JSON)
                                .contentType(ContentType.JSON);
        }

        private static void printRequestLogInReport(
                        RequestSpecification requestSpecification) {
                QueryableRequestSpecification queryableRequestSpecification = SpecificationQuerier
                                .query(requestSpecification);
                ExtentReportManager.logInfoDetails(
                                "Endpoint is " + queryableRequestSpecification.getBaseUri());
                ExtentReportManager.logInfoDetails(
                                "Method is " + queryableRequestSpecification.getMethod());
                // As per discussion with Yamini, we should not expose headers in the test
                // report
                // ExtentReportManager.logInfoDetails("Request Headers are----->>>>> ");
                // ExtentReportManager.logInfoDetails(queryableRequestSpecification.getHeaders().asList().toString());
                ExtentReportManager.logInfoDetails("Request Body is----->>");
                ExtentReportManager.logJson(queryableRequestSpecification.getBody());
        }

        private static Response printResponseLogInReport(Response response) {
                ExtentReportManager.logInfoDetails(
                                "Response Status is " + response.getStatusCode());
                // ExtentReportManager.logInfoDetails("Response Headers are---->>>>");
                // ExtentReportManager.logInfoDetails(response.getHeaders().asList().toString());
                ExtentReportManager.logInfoDetails("Response Body is---->>>> ");
                ExtentReportManager.logJson(response.getBody().prettyPrint());
                ExtentReportManager.logInfoDetails("Response time is in milliseconds"
                                + " " + response.getTimeIn(TimeUnit.MILLISECONDS));
                return response;
        }

        public static Response performPost(
                        String endPoint, String requestPayload, Map<String, String> headers) {
                RequestSpecification requestSpecification = getRequestSpecificationPost(endPoint, requestPayload,
                                headers);
                Response response = requestSpecification.post();
                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
                /*
                 * return
                 * RestAssured.given().log().all().baseUri(endPoint).headers(headers).
                 * contentType(ContentType.JSON)
                 * .body(requestPayload).post().then().log().all().extract().response();
                 */
        }

        public static Response performPost(
                        String endPoint, String requestPayload, Map<String, String> headers,
                        Map<String, String> queryParams) {
                RequestSpecification requestSpecification = getRequestSpecificationPost(endPoint, requestPayload,
                                headers, queryParams);
                Response response = requestSpecification.post();
                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
        }

        public static Response performPut(
                        String endPoint, String requestPayload, Map<String, String> headers) {
                RequestSpecification requestSpecification = getRequestSpecificationPost(endPoint, requestPayload,
                                headers);
                Response response = requestSpecification.put();

                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
        }

        public static Response performPatch(
                        String endPoint, String requestPayload, Map<String, String> headers) {
                RequestSpecification requestSpecification = getRequestSpecificationPost(endPoint, requestPayload,
                                headers);
                Response response = requestSpecification.patch();

                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
        }

        public static Response performGet(
                        String endPoint, Map<String, String> headers) {
                RequestSpecification requestSpecification = getRequestSpecificationGet(endPoint, headers);
                Response response = requestSpecification.get();
                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
        }

        public static Response performGet(
                        String endPoint, Map<String, String> headers, Map<String, String> queryParams) {
                RequestSpecification requestSpecification = getRequestSpecificationGet(endPoint, headers, queryParams);
                Response response = requestSpecification.get();
                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
        }

        public static Response performGet(
                        String endPoint, Map<String, String> headers, String id) {
                RequestSpecification requestSpecification = getRequestSpecificationGet(endPoint + id, headers);
                Response response = requestSpecification.get();
                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
        }

        public static Response performDelete(
                        String endPoint, Map<String, String> headers) {
                RequestSpecification requestSpecification = getRequestSpecificationDelete(endPoint, headers);
                Response response = requestSpecification.delete();
                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);
                return response;
        }

        public static Response uploadImageWithHeaders(String endPoint,
                        String imagePath, String paramName, Map<String, String> headers) {
                // Set the base URI of the API endpoint
                RestAssured.baseURI = endPoint;

                // Specify the image file to upload
                File imageFile = new File(imagePath);

                // Send a POST request with the image file in the request body and headers
                RequestSpecification requestSpecification = RestAssured.given()
                                .log()
                                .all()
                                .baseUri(endPoint)
                                .multiPart("image", imageFile) // "image" is the key to access the
                                // file in the API endpoint
                                .headers(headers) // Set authorization header
                                .multiPart(paramName, imageFile,
                                                "multipart/form-data"); // Specify image file as form-data
                Response response = requestSpecification.post();

                // printRequestLogInReport(requestSpecification);
                // printResponseLogInReport(response);

                return response;
        }

        public static Response uploadFile(String endPoint, String filePath,
                        String paramName, Map<String, String> headers) {
                // Set the base URI of the API endpoint
                RestAssured.baseURI = endPoint;

                // Specify the CSV file to upload
                File file = new File(filePath);

                // Send a POST request with the file in the request body and headers
                RequestSpecification requestSpecification = RestAssured.given()
                                .log()
                                .all()
                                .baseUri(endPoint)
                                .multiPart(paramName, file) // paramName is the key to access the
                                // file in the API endpoint
                                .header("Accept", "text/csv")
                                .headers(headers) // Set authorization header
                                .contentType("multipart/form-data"); // Set content type as
                // multipart form data
                Response response = requestSpecification.post();
                printRequestLogInReport(requestSpecification);
                printResponseLogInReport(response);

                return response;
        }

        public static void extractCSVFromResponse(Response response, String filePath)
                        throws IOException {
                // Get the response body as a string
                String responseBody = response.getBody().asString();

                // Create directories if they don't exist
                Path path = Paths.get(filePath);
                Files.createDirectories(path.getParent());

                // Write the response body (CSV content) to the specified file path
                try (FileOutputStream outputStream = new FileOutputStream(filePath)) {
                        outputStream.write(responseBody.getBytes());
                }
        }

        public static void extractFileFromResponse(Response response, String filePath)
                        throws IOException {
                // Get the input stream from the response body
                InputStream inputStream = response.getBody().asInputStream();

                // Create directories if they don't exist
                Path path = Paths.get(filePath);
                Files.createDirectories(path.getParent());

                // Write the input stream to the specified file path
                try (FileOutputStream outputStream = new FileOutputStream(filePath)) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                                outputStream.write(buffer, 0, bytesRead);
                        }
                }

                // Close the input stream
                inputStream.close();
        }

        public static String get_a_particular_field_from_the_response(
                        Response response, String propertyName) {
                // Response body
                ResponseBody bdy = response.getBody();
                // convert response body to string
                String b = bdy.asString();
                // JSON Representation from Response Body
                JsonPath j = response.jsonPath();
                String propertyValue = j.getString(propertyName);
                ExtentReportManager.logInfoDetails(
                                propertyName + "value is----->>" + propertyValue);
                return propertyValue;
        }

        public static void json_Response_Schema_Validation(
                        Response response, String filePath) {
                // Response body
                ResponseBody bdy = response.getBody();
                // convert response body to string
                String rb = bdy.asString();
                ExtentReportManager.logPassDetails(
                                "Response schema is matched with expected Schema -----> "
                                                + response.then().assertThat().body(
                                                                JsonSchemaValidator.matchesJsonSchema(
                                                                                new File(filePath))));
        }

        public static void verify_status_code(Response response, int exp_statusCode) {
                response.then().assertThat().statusCode(exp_statusCode);
                ExtentReportManager.logPassDetails(
                                "Expected Status Code is:" + exp_statusCode + " matched with Actual Status Code: "
                                                + response.getStatusCode());
        }
}
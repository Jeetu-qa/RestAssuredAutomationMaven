package RestAssured.Day76;

import framework.IO;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.datafaker.Faker;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertTrue;

public class ContinuationofUnderstandingHTTPMethodsviaRestAssured2 {

    @BeforeClass
    public void setup() {

        RestAssured.baseURI = "https://qnajbqxmpbmndnwdqswq.supabase.co/functions/v1";
    }

    @Test(description = "Viewing the Account Details", priority = 1)
    public void viewAccountDetails() {

        //String response = given()
        Response response = given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI0NmMwYWViYS03YTM1LTRjYzMtYTM2MC04ZDk1NjYxOGIyOGYiLCJjbGllbnRfaWQiOiJqd3RfYzJBekVVNmVnZER5dlJPNCIsIm5hbWUiOiJqZWV0dTMwanVuZUBnbWFpbC5jb20iLCJyb2xlIjoiYXV0aGVudGljYXRlZCIsImlhdCI6MTc4MDU5ODk1NywiZXhwIjoxNzgwNjAyNTU3fQ.zLJbXThkrxBtC2HtFprUbAusNkauliCiiQcV8tW_OUk")
                .queryParam("account_id", System.getProperty("Account Number")) //Syntax for passing the query parameter
                .when()
                .get("/view-account")
                .then()
                .extract().response();
        //IO.println(response);
        IO.println(response.getBody().asPrettyString());
        Assert.assertTrue(response.jsonPath().getBoolean("success"),
        "Expected 'success' to be true, but the response was: " +response.asString());

    }

    @Test(description = "Modifying the Account Details",priority = 2)
    public void modifyAccountDetails(){

        Faker faker = new Faker();
        String jsonPayload= """
                {
                    "account_id": "%s",
                    "email": "%s",
                    "phone": "%s"
                }
                """.formatted(System.getProperty("Account Number"),faker.internet().emailAddress(),faker.phoneNumber().phoneNumber());
        Response response = given()
                .contentType(ContentType.JSON)
                .header("Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI0NmMwYWViYS03YTM1LTRjYzMtYTM2MC04ZDk1NjYxOGIyOGYiLCJjbGllbnRfaWQiOiJqd3RfYzJBekVVNmVnZER5dlJPNCIsIm5hbWUiOiJqZWV0dTMwanVuZUBnbWFpbC5jb20iLCJyb2xlIjoiYXV0aGVudGljYXRlZCIsImlhdCI6MTc4MDU5ODk1NywiZXhwIjoxNzgwNjAyNTU3fQ.zLJbXThkrxBtC2HtFprUbAusNkauliCiiQcV8tW_OUk")
                .body(jsonPayload)
                .when()
                .patch("/patch-account")
                .then()
                .extract().response();

        IO.println(response.getBody().asPrettyString());
        Assert.assertTrue(response.jsonPath().getBoolean("success"));

        String message=response.jsonPath().getString("message");
        Assert.assertEquals(message,"Account patched successfully");
    }

    @Test(description = "Deleting the Account Details",priority = 3)
    public void deleteAccountDetails(){

        String jsonPayload= """
                {
                    "account_id": "%s"
                }
        """.formatted(System.getProperty("Account Number"));

        Response response = given()
                .contentType(ContentType.JSON)
                .body(jsonPayload)
                .header( "Authorization","Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiI0NmMwYWViYS03YTM1LTRjYzMtYTM2MC04ZDk1NjYxOGIyOGYiLCJjbGllbnRfaWQiOiJqd3RfYzJBekVVNmVnZER5dlJPNCIsIm5hbWUiOiJqZWV0dTMwanVuZUBnbWFpbC5jb20iLCJyb2xlIjoiYXV0aGVudGljYXRlZCIsImlhdCI6MTc4MDU5ODk1NywiZXhwIjoxNzgwNjAyNTU3fQ.zLJbXThkrxBtC2HtFprUbAusNkauliCiiQcV8tW_OUk")
                .when()
                .delete("/delete-account")
                .then()
                .extract().response();

        IO.println(response.getBody().asPrettyString());

        Assert.assertTrue(response.jsonPath().getBoolean("success"));

    }
}
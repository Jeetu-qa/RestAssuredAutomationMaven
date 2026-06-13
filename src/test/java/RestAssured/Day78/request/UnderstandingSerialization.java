package RestAssured.Day78.request;

import RestAssured.Day77.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.datafaker.Faker;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UnderstandingSerialization extends BaseTest {
    String accountNumber = "";
    Faker faker = new Faker();

    @Test(description = "Perform Creation of Accounts", priority = 1)
    public void createAccount() {
        int randomBalance = faker.number().numberBetween(1000, 10000);

        List<String> typesOfAccounts = Arrays.asList("personal", "business", "joint");

        //Picks a random number between 0 to 3 in this case
        int number = ThreadLocalRandom.current().nextInt(0, typesOfAccounts.size());
        String accountType = typesOfAccounts.get(number);

        RequestPOJO request = new RequestPOJO();
        request.setAccountType(accountType);
        request.setCountry(faker.address().country());
        request.setCity(faker.address().city());
        request.setState(faker.address().state());
        request.setZipCode(faker.address().zipCode());
        request.setEmail(faker.internet().emailAddress());
        request.setPhone(faker.phoneNumber().phoneNumber());
        request.setCurrency("INR");
        request.setInitialBalance(randomBalance);
        request.setAccountHolderName(faker.name().firstName() + " " + faker.name().lastName());
        request.setAddressLine1(faker.address().streetAddress());
        request.setAddressLine2(faker.address().secondaryAddress());

        /*String jsonPayload = """
                    {
                     "account_holder_name": "%s",
                    "initial_balance": %d,
                    "account_type": "%s",
                    "currency": "%s",
                    "email": "%s",
                    "phone": "%s",
                    "address_line1": "%s",
                    "address_line2": "%s",
                    "city": "%s",
                    "state": "%s",
                    "zip_code": "%s",
                    "country": "%s" 
                    }
                """.formatted(faker.name().firstName(), randomBalance, accountType, "INR", faker.internet().emailAddress(), faker.phoneNumber().phoneNumber(),
                faker.address().streetAddress(), faker.address().secondaryAddress(), faker.address().city(), faker.address().state(), faker.address().zipCode(), faker.address().country());
*/
        Response response = given()
                //.filter(new AllureRestAssured()) ---for getting test body, in allure report
                .contentType(ContentType.JSON)
                .header("Authorization", System.getProperty("accessToken"))
                .header("apikey", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFuYWpicXhtcGJtbmRud2Rxc3dxIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjQyMDA3OTMsImV4cCI6MjA3OTc3Njc5M30.gu96y5-EvK1a1BQWxNvQpJ-8st-fP_zLFsuVVtGif9c")
                .body(request) //Request Body
                .when()
                .post("/create-account"); //Performing the POST API Call

        IO.println("Status Code: " + response.statusCode());
        IO.println("Response Body:\n" + response.getBody().asPrettyString());

        if (response.statusCode() != 200) {
            Assert.fail("Expected 200 but got " + response.statusCode() + ". Response: " + response.getBody().asString());
        }

        response.then()
                //Checks if all the given keys are present in the JSON Response
                .body("", allOf(hasKey("success"), hasKey("message"), hasKey("data")))

                //Checks if the message is of String data type or not
                .body("message", isA(String.class))

                //Checks if the success field is of Boolean data type or not
                .body("success", isA(Boolean.class))

                //Checks if the data type of the "data" is Object or not
                .body("data", isA(Object.class))

                //Validating the keys inside the data
                .body("data", allOf(hasKey("account_id"), hasKey("account_holder_name"), hasKey("account_type"),
                        hasKey("currency"), hasKey("email"), hasKey("phone"), hasKey("address_line1"), hasKey("address_line2"),
                        hasKey("city"), hasKey("state"), hasKey("zip_code"), hasKey("country"), hasKey("balance"), hasKey("created_at")))

                //Checks if the data type of the balance is Integer
                .body("data.balance", isA(Integer.class))
                .extract().response();


       IO.println(response.getBody().asPrettyString());


           }


}
package RestAssured.Day79;


import framework.IO;
import RestAssured.Day77.BaseTest;
import RestAssured.Day78.request.RequestPOJO;
import RestAssured.Day78.response.ResponsePOJO;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import net.datafaker.Faker;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UnderstandingHamcrestMatchers extends BaseTest {
    String accountNumber = "";
    Faker faker = new Faker();

    @Test(description = "Perform Creation of Accounts", priority = 1)
    public void createAccount() {
        int randomBalance = faker.number().numberBetween(1000, 10000);

        while (randomBalance < 1000) {
            randomBalance = faker.number().numberBetween(1000, 10000);
        }
        List<String> typesOfAccounts = Arrays.asList("personal", "business", "joint");

        //Picks a random number between 0 to 3 in this case
        int number = ThreadLocalRandom.current().nextInt(0, typesOfAccounts.size());
        String accountType = typesOfAccounts.get(number);

        RequestPOJO request = new RequestPOJO();
                request.setAccountType(accountType)
                .setCountry(faker.address().country())
                .setCity(faker.address().city())
                .setState(faker.address().state())
                .setZipCode(faker.address().zipCode())
                .setEmail(faker.internet().emailAddress())
                .setPhone(faker.phoneNumber().phoneNumber())
                .setCurrency("INR")
                .setInitialBalance(randomBalance)
                .setAccountHolderName(faker.name().firstName() + " " + faker.name().lastName())
                .setAddressLine1(faker.address().streetAddress())
                .setAddressLine2(faker.address().secondaryAddress());


        ResponsePOJO response = given()
                .filter(new AllureRestAssured()) //---for getting test body, in allure report
                .contentType(ContentType.JSON)
                .header("Authorization", System.getProperty("accessToken"))
                //.header("apikey", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6InFuYWpicXhtcGJtbmRud2Rxc3dxIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NjQyMDA3OTMsImV4cCI6MjA3OTc3Njc5M30.gu96y5-EvK1a1BQWxNvQpJ-8st-fP_zLFsuVVtGif9c").body(request) //Request Body
                .body(request) //Request Body (Serialization --> Converting the JAVA Object to JSON)
                .when()
                .post("/create-account") //Performing the POST API Call
                //.then().statusCode(200)

                .then()
                //.log().body()
                .statusCode(200)
                //Checks if all the given keys are present in the JSON Response
                .body("", allOf(hasKey("success"), hasKey("message"), hasKey("data")))

                //Checks if the message is of String data type or not
                .body("message", isA(String.class))

                //Checks if the success field is of Boolean data type or not
                .body("success", isA(Boolean.class))

                //Checks if the data type of the "data" is Object or not
                .body("data", isA(Object.class))

                //Validating the keys inside the data
                .body("data", allOf(hasKey("account_id"), hasKey("account_holder_name"), hasKey("account_type"), hasKey("currency"), hasKey("email"), hasKey("phone"), hasKey("address_line1"), hasKey("address_line2"), hasKey("city"), hasKey("state"), hasKey("zip_code"), hasKey("country"), hasKey("balance"), hasKey("created_at")))

                //Checks if the data type of the balance is Integer
                .body("data.balance", isA(Integer.class))


//Checks the data type of balance in integer
                .body("data.balance", isA(Integer.class))
                .body("data.balance", equalTo(request.getInitialBalance()))

                //Request and response fields validation
                .body("data.account_holder_name", isA(String.class))
                .body("data.account_holder_name", equalToIgnoringCase(request.getAccountHolderName()))

                .body("data.account_type", isA(String.class))
                .body("data.account_type", equalToIgnoringCase(request.getAccountType()))

                .body("data.currency", isA(String.class))
                .body("data.currency", equalToIgnoringCase(request.getCurrency()))

                .body("data.email", isA(String.class))
                .body("data.email", equalToIgnoringCase(request.getEmail()))

                .body("data.phone", isA(String.class))
                .body("data.phone", equalToIgnoringCase(request.getPhone()))

                .body("data.address_line1", isA(String.class))
                .body("data.address_line1", equalToIgnoringCase(request.getAddressLine1()))

                .body("data.address_line2", isA(String.class))
                .body("data.address_line2", equalToIgnoringCase(request.getAddressLine2()))

                .body("data.city", isA(String.class))
                .body("data.city", equalToIgnoringCase(request.getCity()))

                .body("data.state", isA(String.class))
                .body("data.state", equalToIgnoringCase(request.getState()))

                .body("data.zip_code", isA(String.class))
                .body("data.zip_code", equalToIgnoringCase(request.getZipCode()))

                .body("data.country", isA(String.class))
                .body("data.country", equalToIgnoringCase(request.getCountry()))


                .extract().response().as(ResponsePOJO.class); //Deserialization of data(Converting the JSON Response to JAVA Object)

        IO.println(response.toString());
         accountNumber = response.getData().getAccountID();
        IO.println("Account Number: " + accountNumber);

    }


}
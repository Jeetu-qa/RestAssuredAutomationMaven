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

public class UnderstandingHamcrestMatchersSpecBuilder extends BaseTest {
    String accountNumber = "";
    Faker faker = new Faker();
    SpecBuilder specBuilder = new SpecBuilder();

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
                request.setAccountHolderName(faker.name().firstName() + " " + faker.name().lastName())
                .setAccountType(accountType)
                .setCountry(faker.address().country())
                .setCity(faker.address().city())
                .setState(faker.address().state())
                .setZipCode(faker.address().zipCode())
                .setEmail(faker.internet().emailAddress())
                .setPhone(faker.phoneNumber().phoneNumber())
                .setCurrency("INR")
                .setInitialBalance(randomBalance)
                .setAddressLine1(faker.address().streetAddress())
                .setAddressLine2(faker.address().secondaryAddress());


        ResponsePOJO response = given()
                .spec(specBuilder.getRequestSpecification(request)) //Using the Request Spec Builder
                .when()
                .post("/create-account") //Performing the POST API Call
                //.then().statusCode(200)

                .then()
                .log().ifValidationFails()
                .log().body()
                .spec(specBuilder.getResponseSpecification (200,request)) //Using the Response Spec Builder

                .extract().response().as(ResponsePOJO.class); //Deserialization of data(Converting the JSON Response to JAVA Object)

        IO.println(response.toString());
        accountNumber = response.getData().getAccountID();
        IO.println("Account Number: " + accountNumber);

    }


}
package RestAssured.Day80;

import RestAssured.Day78.response.ViewAllAccountsPOJODay80;
import framework.IO;
import RestAssured.Day77.BaseTest;
import RestAssured.Day78.request.RequestPOJO;
import RestAssured.Day78.request.PatchAccountPOJODay80;
import RestAssured.Day78.response.ResponsePOJO;
import RestAssured.Day78.response.ViewAccountPOJODay80;
import RestAssured.Day78.response.ViewCurrencyPOJODay80;
import RestAssured.Day79.SpecBuilder;
import io.restassured.response.Response;
import lombok.experimental.FieldDefaults;
import net.datafaker.Faker;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasSize;

@FieldDefaults(level = lombok.AccessLevel.PRIVATE)

public class QueryParameter extends BaseTest {

    String accountNumber;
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


        ResponsePOJO response = given() //Why we are saving in ReponsePOJO response?
                .spec(specBuilder.getRequestSpecification(request)) //Using the Request Spec Builder
                .when()
                .post("/create-account") //Performing the POST API Call
                //.then().statusCode(200)

                .then()
                .log().ifValidationFails()
                .log().body()
                .spec(specBuilder.getResponseSpecification(200, request)) //Using the Response Spec Builder

                .extract().response().as(ResponsePOJO.class); //Deserialization of data(Converting the JSON Response to JAVA Object)

        IO.println(response.toString());
        accountNumber = response.getData().getAccountID();
        IO.println("Account Number: " + accountNumber);

    }

    @Test(description = "Viewing the Account Details", priority = 2)
    public void viewAccountDetails() {
        Map<String, Object> map = new HashMap<>();
        map.put("account_id", accountNumber);
        ViewAccountPOJODay80 res = given()  //Why we are saving in Reponse response?
                .spec(specBuilder.getRequestSpecification())
                //.queryParam("account_id", accountNumber) //Here we are passing the query parameter
                .queryParams(map) //Here we are passing the query parameter as a map
                .when()
                .get("/view-account")
                .then()
                .spec(specBuilder.getResponseSpecification(200))
                .extract().response().as(ViewAccountPOJODay80.class);
        Assert.assertEquals(res.getData().getAccountId(), accountNumber);
    }


    @Test(description = "Viewing Currency details", priority = 3)
    public void viewCurrencyDetails() {
        // Implementation for viewing currency details
        ViewCurrencyPOJODay80 res = given()  //Why we are saving in ViewCurrencyPOJODay80 response?
                .spec(specBuilder.getRequestSpecification())
                .queryParam("include_inactive", "true") //Here we are passing the query parameter
                .when()
                .get("/manage-currencies")
                .then()
                .log().ifValidationFails()
                .spec(specBuilder.getResponseSpecification(200))
                .extract().response().as(ViewCurrencyPOJODay80.class);

        res.getCurrencies().forEach(currency -> {
            System.out.println("Currency Code: " + currency.getCode());
            System.out.println("Currency Name: " + currency.getName());
            System.out.println("Currency Symbol: " + currency.getSymbol());
            System.out.println("Is Active: " + currency.getIsActive());
            System.out.println("Created At: " + currency.getCreatedAt());
            System.out.println("Updated At: " + currency.getUpdatedAt());
            System.out.println("-----------------------------------");
        });

        //List<String> currencyName = res.getCurrencies().stream().map(s -> s.getCode()).collect(Collectors.toList());
        //IO.println(currencyName);


    }


    @Test(description = "Performing API modifications in Accounts", priority = 4)
    public void viewPatchAccountDetails() {
        PatchAccountPOJODay80 req = new PatchAccountPOJODay80();
        req.setAccountId(accountNumber)
                .setAccountHolderName(faker.name().firstName() + " " + faker.name().lastName());

        ResponsePOJO response = given()
                .spec(specBuilder.getRequestSpecification(req))
                .log().body()//Logs the request body onto the console
                .when()
                .patch("/patch-account")
                .then()
                //.log().ifValidationFails()
                .spec(specBuilder.getResponseSpecification(200))
                .extract().response().as(ResponsePOJO.class);
        //IO.println(response.getBody().asPrettyString());
        IO.println(response.toString());


    }

    @Test(description = "Viewing the Account Details", priority = 5)
    public void viewAccountDetailsAll() {

        Map<String, Object> map = new HashMap<>();
        map.put("currency", "INR");
        map.put("limit", 50);
        map.put("sort_by", "account_holder_name");
        map.put("order", "asc");

        ViewAllAccountsPOJODay80 response = given()  //Why we are saving in ViewAllAccountsPOJODay80 response?
                .spec(specBuilder.getRequestSpecification())
                .queryParams(map) //it will be passing all the query params in the form of map
                 .when()
                .get("/list-accounts")
                .then()
                .body("data",hasSize(50)) //Here we are validating the size of the data array in the response body
                .extract().response().as(ViewAllAccountsPOJODay80.class);
        //Assert.assertTrue(response.getData().size() == 50);
        int actualLimit = map.get("limit") instanceof Integer ? (Integer) map.get("limit") : 50;
        Assert.assertTrue(response.getData().size()<= actualLimit);

    }
}
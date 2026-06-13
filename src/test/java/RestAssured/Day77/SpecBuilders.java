package RestAssured.Day77;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.http.ContentType;

/**
 * Simple helper to build reusable RestAssured specifications used by tests.
 * Created to resolve missing symbol errors and provide a sensible default
 * request/response specification (JSON content type and optional Authorization
 * header taken from System property "accessToken").
 */
public class SpecBuilders {

    private final RequestSpecification requestSpec;
    private final ResponseSpecification responseSpec;

    public SpecBuilders() {
        String token = System.getProperty("accessToken", "");

        RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
        if (!token.isEmpty()) {
            // System property expected to contain the full value, e.g. "Bearer <token>"
            reqBuilder.addHeader("Authorization", token);
        }
        reqBuilder.setContentType(ContentType.JSON);
        this.requestSpec = reqBuilder.build();

        ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
        resBuilder.expectContentType(ContentType.JSON);
        this.responseSpec = resBuilder.build();
    }

    public RequestSpecification getRequestSpec() {
        return requestSpec;
    }

    public ResponseSpecification getResponseSpec() {
        return responseSpec;
    }
}
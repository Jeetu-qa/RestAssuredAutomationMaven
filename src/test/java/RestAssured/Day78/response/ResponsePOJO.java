package RestAssured.Day78.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;
import lombok.ToString;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
//It will automatically overrides the .toString() method present in the Object class and generate a proper data
//@Accessors(chain = true) //Ensures the concept of method chaining across all the setter methods
public class ResponsePOJO {

    boolean success;
    String message;
    Data data;

    @Getter
    @Setter
    @FieldDefaults(level = AccessLevel.PRIVATE)
@ToString
    public static class Data{

@JsonProperty("account_id")
String accountID;

        @JsonProperty("account_holder_name") //Here we are passing the actual JSON key
         String accountHolderName; //Here we can maintain the variable name of your choice

        @JsonProperty("initial_balance")
         int initialBalance;

        @JsonProperty("account_type")
         String accountType;
        String balance;

       // @NonNull //Ensuring that this particular field is not a null value
        String email;
        String phone;

        @JsonProperty("currency")
         String currency;


        @JsonProperty("address_line1")
         String addressLine1;

        @JsonProperty("address_line2")
         String addressLine2;

        @JsonProperty("city")
         String city;

        @JsonProperty("state")
         String state;

        @JsonProperty("zip_code")
         String zipCode;

        @JsonProperty("country")
         String country;




        @JsonAlias({"created_at"}) // Accepts "created_at" from the API response in addition to the default field name
        String createdDate;


        @JsonProperty("updated_at")
        String updatedAt;

    }
}
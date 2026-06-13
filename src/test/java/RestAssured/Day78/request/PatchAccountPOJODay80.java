package RestAssured.Day78.request;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)  // Skips null AND empty-string fields — stricter than NON_NULL
//@JsonInclude(JsonInclude.Include.NON_EMPTY) // Skips only empty-string fields, but includes null fields
@Data
@NoArgsConstructor  //Generates a default constt, at the run time
@AllArgsConstructor //Generates a parametrize constt.. based on the variables declared at the run time
@Accessors(chain=true) //All the setter method will be chained
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PatchAccountPOJODay80 implements RequestData {
    @JsonProperty("account_id")
    String accountId;

    @JsonProperty("account_holder_name")
    String accountHolderName;

    @JsonProperty("account_type")
            @JsonIgnore
    String accountType;

    @JsonProperty("currency")
    @JsonIgnore
    String currency;

    @JsonProperty("email")
    @JsonIgnore
    String email;

    @JsonProperty("phone")
    @JsonIgnore
    String phone;

    @JsonProperty("address_line1")
    @JsonIgnore
    String addressLine1;

    @JsonProperty("address_line2")
    @JsonIgnore
    String addressLine2;

    @JsonProperty("city")
    @JsonIgnore
    String city;

    @JsonProperty("state")
    @JsonIgnore
    String state;

    @JsonProperty("zip_code")
    @JsonIgnore
    String zipCode;

    @JsonProperty("country")
    @JsonIgnore
    String country;
}
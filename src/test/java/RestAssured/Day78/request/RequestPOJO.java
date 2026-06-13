package RestAssured.Day78.request;
//POJO --> Plain Old Java Object
//That particular class will consist of setter and getter methods only. No business logic at all

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sun.net.httpserver.Request;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE) //Ensures that all the variables are having private access modifier by default
@Accessors(chain = true) //Ensures the concept of method chaining across all the setter methods
public class RequestPOJO implements RequestData{
    //Here we are maintaining the variable name, same as the JSON keys so that during the time of serialization, proper mapping will happen and we will get the desired output.

    @JsonProperty("account_holder_name") //Here we are passing the actual JSON key
    private String accountHolderName; //Here we can maintain the variable name of your choice

    @JsonProperty("initial_balance")
    private int initialBalance;


    @JsonProperty("account_type")
    private String accountType;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("email")
    private String email;
    @JsonProperty("address_line1")
    private String addressLine1;
    @JsonProperty("address_line2")
    private String addressLine2;
    @JsonProperty("city")
    private String city;
    @JsonProperty("state")
    private String state;
    @JsonProperty("zip_code")
    private String zipCode;
    @JsonProperty("country")
    private String country;

    @JsonProperty("phone")
    private String phone;

/*

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public int getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(int initialBalance) {
        this.initialBalance = initialBalance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getAddressLine1() {
        return addressLine1;
    }

    public void setAddressLine1(String addressLine1) {
        this.addressLine1 = addressLine1;
    }

    public String getAddressLine2() {
        return addressLine2;
    }

    public void setAddressLine2(String addressLine2) {
        this.addressLine2 = addressLine2;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }



    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }


    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

*/


}
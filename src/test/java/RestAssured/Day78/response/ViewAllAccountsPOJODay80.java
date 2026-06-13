package RestAssured.Day78.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ViewAllAccountsPOJODay80 {
    @JsonProperty("success")
    Boolean success;

    @JsonProperty("data")
    List<Data> data;

    @JsonProperty("pagination")
    Pagination pagination;

    @JsonProperty("links")
    Links links;

    @JsonProperty("sort")
    Sort sort;

    @JsonProperty("filters")
    Filters filters;

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @lombok.Data
    @NoArgsConstructor
    @AllArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public static class Data {
        @JsonProperty("account_id")
        String accountId;

        @JsonProperty("account_holder_name")
        String accountHolderName;

        @JsonProperty("account_type")
        String accountType;

        @JsonProperty("currency")
        String currency;

        @JsonProperty("email")
        String email;

        @JsonProperty("phone")
        String phone;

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

        @JsonProperty("balance")
        Integer balance;

        @JsonProperty("created_at")
        String createdAt;

        @JsonProperty("updated_at")
        String updatedAt;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @lombok.Data
    @NoArgsConstructor
    @AllArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public class Pagination {
        @JsonProperty("page")
        Integer page;

        @JsonProperty("limit")
        Integer limit;

        @JsonProperty("total")
        Integer total;

        @JsonProperty("total_pages")
        Integer totalPages;

        @JsonProperty("has_next")
        Boolean hasNext;

        @JsonProperty("has_prev")
        Boolean hasPrev;

        @JsonProperty("next_page")
        Integer nextPage;

        @JsonProperty("prev_page")
        Object prevPage;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @lombok.Data
    @NoArgsConstructor
    @AllArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public class Links {
        @JsonProperty("self")
        String self;

        @JsonProperty("first")
        String first;

        @JsonProperty("prev")
        Object prev;

        @JsonProperty("next")
        String next;

        @JsonProperty("last")
        String last;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @lombok.Data
    @NoArgsConstructor
    @AllArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public class Sort {
        @JsonProperty("sort_by")
        String sortBy;

        @JsonProperty("order")
        String order;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonInclude(JsonInclude.Include.NON_NULL)
    @lombok.Data
    @NoArgsConstructor
    @AllArgsConstructor
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public class Filters {
        @JsonProperty("account_type")
        Object accountType;

        @JsonProperty("currency")
        String currency;

        @JsonProperty("search")
        Object search;

        @JsonProperty("min_balance")
        Object minBalance;

        @JsonProperty("max_balance")
        Object maxBalance;
    }
}
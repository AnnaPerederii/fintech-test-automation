package framework;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public abstract class ApiClient {

    String baseUrl = "";

    protected String getBaseUrl() {
        return baseUrl;
    }

    protected RequestSpecification buildRequestSpec() {
        RequestSpecification requestSpecBuilder = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.ANY)
                .setBaseUri(getBaseUrl())
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
        return requestSpecBuilder;
    }

}

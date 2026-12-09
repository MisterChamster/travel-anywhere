package com.sabre.travelanywherebe.common;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;

import java.util.Map;

/**
 * Common setup for backend API tests.
 * Backend address can be changed with -DbaseUrl=http://host:port
 */
public abstract class BaseApiTest {

    @BeforeClass
    public void setUpRestAssured() {
        RestAssured.baseURI = System.getProperty("baseUrl", "http://localhost:8080");
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    protected Response postBooking(Map<String, Object> body) {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .body(body)
                .post("/booking");
    }
}

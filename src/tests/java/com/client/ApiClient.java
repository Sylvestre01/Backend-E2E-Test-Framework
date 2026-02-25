package com.client;

import com.model.RegistrationRequestDTO;
import com.model.TransactionRequestDTO;
import com.model.UpdatePersonalDataRequestDTO;
import com.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class ApiClient {
    private final String baseUrl;
    private Cookie sessionCookie;

    public ApiClient() {
        this.baseUrl = ConfigReader.getBaseUrl();
        RestAssured.baseURI = baseUrl;
        RestAssured.registerParser("text/plain", Parser.JSON);
    }

    public Response signUp(RegistrationRequestDTO requestBody) {
        Response response = given()
                .contentType("application/json")
                .body(requestBody)
                .post("/public/sign-up")
                .then()
                .extract().response();

        sessionCookie = response.getDetailedCookie("JSESSIONID");
        if (sessionCookie == null) {
            throw new RuntimeException("JSESSIONID cookie not found after sign-up");
        }
        System.out.println("Cookies Extracted");
        return response;
    }

    private RequestSpecification withSession() {
        if (sessionCookie == null) {
            throw new IllegalStateException("No session cookie. Please sign up first.");
        }
        return given().cookie(sessionCookie);
    }

    public Response submitPersonalData(UpdatePersonalDataRequestDTO requestBody) {
        return withSession()
                .contentType("application/json")
                .body(requestBody)
                .post("/api/personal-data")
                .then()
                .extract().response();
    }

    public Response addFunds(TransactionRequestDTO requestBody) {
        return withSession()
                .contentType("application/json")
                .body(requestBody)
                .post("/api/add-funds")
                .then()
                .extract().response();
    }

    public Response getBalance() {
        return withSession()
                .get("/api/balance")
                .then()
                .extract().response();
    }

    public Response getPayments() {
        return withSession()
                .get("/api/payments")
                .then()
                .extract().response();
    }
}

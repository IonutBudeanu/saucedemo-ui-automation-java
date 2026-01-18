package com.saucedemo.api;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * Demo "backend-style" checks.
 * SauceDemo is primarily a UI demo app; these are examples only.
 */
public class SauceDemoHealthApiTest {

    static {
        RestAssured.baseURI = "https://www.saucedemo.com";
    }

    @Test
    void homePageIsReachable() {
        given()
                .when()
                .get("/")
                .then()
                .statusCode(200)
                .body(containsString("Swag Labs"));
    }

    @Test
    void staticAssetIsReachable() {
        given()
                .when()
                .get("/favicon.ico")
                .then()
                .statusCode(anyOf(is(200), is(304)));
    }
}

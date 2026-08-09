package org.qafront.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.qafront.config.ConfigManager;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * First API test to verify the framework setup works.
 * Tests GET /users/1 endpoint from JSONPlaceholder public test API
 */
public class GetUserTest {

    @BeforeAll
    public static void setup() {
        // Set the base URI for all requests
        RestAssured.baseURI = ConfigManager.get("base.url");
    }

    @Test
    public void testGetUserById() {
        // Make GET request to /users/1
        Response response = given()
                .when()
                .get("/users/1")
                .then()
                .extract()
                .response();

        // Verify status code is 200
        assertEquals(200, response.getStatusCode(), "Status code should be 200");

        // Verify response contains user information
        String userId = response.jsonPath().getString("id");
        String userName = response.jsonPath().getString("name");
        String userEmail = response.jsonPath().getString("email");

        assertNotNull(userId, "User ID should not be null");
        assertNotNull(userName, "User name should not be null");
        assertNotNull(userEmail, "User email should not be null");

        assertEquals("1", userId, "User ID should be 1");
        assertEquals("Leanne Graham", userName, "User name should be Leanne Graham");

        System.out.println("✓ User retrieved successfully!");
        System.out.println("User ID: " + userId);
        System.out.println("User Name: " + userName);
        System.out.println("User Email: " + userEmail);
    }
}


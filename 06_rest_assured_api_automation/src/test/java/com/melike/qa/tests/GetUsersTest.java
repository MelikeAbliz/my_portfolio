
package com.melike.qa.tests;

import com.melike.qa.base.BaseTest;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GetUsersTest extends BaseTest {

    @Test
    public void shouldGetAllUsers() {

        Response response =
                given()
                .when()
                    .get("/users")
                .then()
                    .statusCode(200)
                    .body("size()", greaterThan(0))
                    .extract().response();

        assertEquals(10, response.jsonPath().getList("$").size());
    }
}

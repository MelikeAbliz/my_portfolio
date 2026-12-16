
package com.melike.qa.tests;

import com.melike.qa.base.BaseTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTest extends BaseTest {

    @Test
    public void shouldDeleteUser() {

        given()
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(200);
    }
}

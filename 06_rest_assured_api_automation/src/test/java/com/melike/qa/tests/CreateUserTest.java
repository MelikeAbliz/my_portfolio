
package com.melike.qa.tests;

import com.melike.qa.base.BaseTest;
import com.melike.qa.utils.TestData;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserTest extends BaseTest {

    @Test
    public void shouldCreateUser() {

        given()
            .contentType("application/json")
            .body(TestData.createUserData())
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("QA Automation Test"))
            .body("userId", equalTo(1));
    }
}

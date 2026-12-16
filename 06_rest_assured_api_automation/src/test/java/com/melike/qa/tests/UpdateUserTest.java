
package com.melike.qa.tests;

import com.melike.qa.base.BaseTest;
import com.melike.qa.utils.TestData;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdateUserTest extends BaseTest {

    @Test
    public void shouldUpdateUser() {

        given()
            .contentType("application/json")
            .body(TestData.updateUserData())
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("Updated QA Test"))
            .body("id", equalTo(1));
    }
}

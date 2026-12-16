
package com.melike.qa.utils;

import java.util.Map;

public class TestData {

    public static Map<String, Object> createUserData() {
        return Map.of(
                "title", "QA Automation Test",
                "body", "REST Assured API Testing",
                "userId", 1
        );
    }

    public static Map<String, Object> updateUserData() {
        return Map.of(
                "id", 1,
                "title", "Updated QA Test",
                "body", "Updated REST Assured Test",
                "userId", 1
        );
    }
}

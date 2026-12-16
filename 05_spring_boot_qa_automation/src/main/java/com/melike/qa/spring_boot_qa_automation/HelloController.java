package com.melike.qa.spring_boot_qa_automation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello! Spring Boot QA Automation is running.";
    }
}
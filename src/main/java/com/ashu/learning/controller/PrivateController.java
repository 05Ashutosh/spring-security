package com.ashu.learning.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/private")
@Tag(name = "Private Controller", description = "private APIs")
public class PrivateController {

    @GetMapping
    public String healthCheck() {
        return "Hello bro";
    }
}

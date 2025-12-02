package com.ashu.learning.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin Controller", description = "admin apis")
public class AdminController {

    // @Secured("ROLE_ADMIN")
    @GetMapping
    public ResponseEntity<String> adminCheck() {
        return ResponseEntity.ok("Welcome,admin");
    }
}

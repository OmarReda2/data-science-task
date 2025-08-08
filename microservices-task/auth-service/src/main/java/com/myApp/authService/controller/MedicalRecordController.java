package com.myApp.authService.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MedicalRecordController {

    @PostMapping("/authToPred")
    public ResponseEntity<Boolean> AuthenticateToPredict(String jwt){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAuth = auth.isAuthenticated();
        return ResponseEntity.ok(isAuth);
    }


}

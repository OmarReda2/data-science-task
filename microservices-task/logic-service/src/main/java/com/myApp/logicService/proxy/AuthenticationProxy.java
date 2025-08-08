package com.myApp.logicService.proxy;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

//@FeignClient(name = "auth-service", url = "http://localhost:8000")
@FeignClient(name = "auth-service")
public interface AuthenticationProxy {

    @PostMapping(value = "/authToPred")
    public Boolean AuthenticateToPredict(
            @RequestHeader("Authorization") String authHeader
    );
}

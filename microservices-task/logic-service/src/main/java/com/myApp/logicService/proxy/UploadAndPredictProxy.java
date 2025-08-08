package com.myApp.logicService.proxy;

import com.myApp.logicService.dto.HouseSaleDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

//@FeignClient(name = "predictClient", url = "http://127.0.0.1:5000")
@FeignClient(name = "flask-app", url = "http://127.0.0.1:5000")
public interface UploadAndPredictProxy {

    @PostMapping(value = "/houseSale")
    public ResponseEntity<String> uploadAndPredImage(
            @RequestBody HouseSaleDto houseSaleDto);
}




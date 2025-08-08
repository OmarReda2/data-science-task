package com.myApp.logicService.controller;

import com.myApp.logicService.Service.HouseSaleService;
import com.myApp.logicService.dao.HouseSaleRepository;
import com.myApp.logicService.dto.HouseSaleDto;
import com.myApp.logicService.entity.HouseSale;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.myApp.logicService.proxy.AuthenticationProxy;
import com.myApp.logicService.proxy.UploadAndPredictProxy;
import com.myApp.logicService.dao.UserRepository;
import com.myApp.logicService.entity.UserApp;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;



@Slf4j
@RestController
@RequiredArgsConstructor
public class HouseSaleController {

    private final HouseSaleRepository houseSaleRepository;
    private final UserRepository userRepository;
    private final HouseSaleService houseSaleService;




    public ResponseEntity<String> hardcodedResponse(
            MultipartFile file,
            String name,
            String email,
            String authHeader,
            Exception ex
    ) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Fallback: service unavailable");
    }





    @PostMapping(value = "/upload-pred")
    @Retry(name = "/upload-pred", fallbackMethod = "hardcodedResponse")
//    @CircuitBreaker(name = "sample-api", fallbackMethod = "hardcodedResponse")
//    @RateLimiter(name = "default")
    public ResponseEntity<String> uploadAndPredImage(@RequestBody HouseSaleDto houseSaleDto,
                                                     @RequestParam String name,
                                                     @RequestParam String email,
                                                     @RequestHeader("Authorization") String authHeader) throws Exception {


        log.info("------------- logging here -------------");
        Boolean authZResponse= houseSaleService.authProxyResponse(authHeader);

        if (!authZResponse) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(HttpStatus.UNAUTHORIZED.toString());
        }

        String response = houseSaleService.predProxyResponse(houseSaleDto);
        Double prediction = houseSaleService.extractResponseFromJson(response);
        HouseSale houseSale = houseSaleService.addHouseSale(email, name, prediction, houseSaleDto);
        
        return ResponseEntity.status(HttpStatus.OK)
                .body(houseSale.toString());
    }




   public ResponseEntity<HouseSale> addHouseSale(HouseSale houseSale){
       HouseSale record = houseSaleRepository.save(houseSale);
        return ResponseEntity.ok(record);
   }


    @PostMapping("/getAllRecord")
    Optional<List<HouseSale>> getAllHouseSaleRecord(@RequestParam String name, @RequestParam String email){

        Optional<UserApp> user = userRepository.findByEmail(email);
        Optional<List<HouseSale>> records = houseSaleRepository
                .findByNameAndUserAppOrderByCreateDtDesc(name, user);

        return records;

    }

}

package com.myApp.logicService.Service;

import com.myApp.logicService.dao.HouseSaleRepository;
import com.myApp.logicService.dao.UserRepository;
import com.myApp.logicService.dto.HouseSaleDto;
import com.myApp.logicService.entity.HouseSale;
import com.myApp.logicService.entity.UserApp;
import com.myApp.logicService.proxy.AuthenticationProxy;
import com.myApp.logicService.proxy.UploadAndPredictProxy;
import com.myApp.logicService.utils.ExtractNumFromJson;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.JSONObject;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RestController
@RequiredArgsConstructor
public class HouseSaleServiceImp implements HouseSaleService {


    private final HouseSaleRepository houseSaleRepository;
    private final UserRepository userRepository;
    private final AuthenticationProxy authProxy;
    private final UploadAndPredictProxy upPredProxy;

    @Override
    public Boolean authProxyResponse(String authHeader) {

        // auth feign 1
        return authProxy.AuthenticateToPredict(authHeader);
    }


    public String predProxyResponse(HouseSaleDto houseSaleDto){
        ResponseEntity<String> predResponse = upPredProxy.uploadAndPredImage(houseSaleDto);
        return predResponse.getBody();
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(prediction);

    }


    public Double extractResponseFromJson(String predictionJson){
        Double prediction = Double.valueOf(new JSONObject(predictionJson).getString("prediction"));
        return prediction;
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(prediction);

    }



    public HouseSale addHouseSale(String email, String name, Double prediction, HouseSaleDto houseSaleDto){

        HouseSale houseSale = new HouseSale(houseSaleDto, name, prediction);
        Optional<UserApp> user = userRepository.findByEmail(email);


        houseSale.setUserApp(user.orElse(null));
        return houseSaleRepository.save(houseSale);

//        addHouseSale(houseSale);
//        return ResponseEntity.ok(record);
    }




    public Optional<List<HouseSale>> getAllHouseSaleRecord(String name, String email){

        Optional<UserApp> user = userRepository.findByEmail(email);
        Optional<List<HouseSale>> records = houseSaleRepository
                .findByNameAndUserAppOrderByCreateDtDesc(name, user);

        return records;
    }



}

package com.myApp.logicService.Service;

import com.myApp.logicService.dto.HouseSaleDto;
import com.myApp.logicService.entity.HouseSale;


import java.util.List;
import java.util.Optional;

public interface HouseSaleService {

    Boolean authProxyResponse(String authHeader);
    String predProxyResponse(HouseSaleDto houseSaleDto);
    Double extractResponseFromJson(String prediction);


    HouseSale addHouseSale(String email, String name, Double prediction, HouseSaleDto houseSaleDto);
    Optional<List<HouseSale>> getAllHouseSaleRecord(String name, String email);


}

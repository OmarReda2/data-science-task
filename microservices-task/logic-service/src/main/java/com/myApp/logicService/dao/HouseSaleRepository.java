package com.myApp.logicService.dao;

import com.myApp.logicService.entity.HouseSale;
import com.myApp.logicService.entity.UserApp;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface HouseSaleRepository extends CrudRepository<HouseSale, Long> {
    Optional<List<HouseSale>> findByNameAndUserAppOrderByCreateDtDesc(String name, Optional<UserApp> user);

}

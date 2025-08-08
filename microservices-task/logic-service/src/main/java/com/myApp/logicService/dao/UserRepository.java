package com.myApp.logicService.dao;

import com.myApp.logicService.entity.UserApp;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends CrudRepository<UserApp, Long> {

    Optional<UserApp> findByEmail(String email);
}

package com.myApp.authService.dao;

import com.myApp.authService.Entity.UserApp;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<UserApp, Long> {

    Optional<UserApp> findByEmail(String email);
}

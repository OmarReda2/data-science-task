package com.myApp.authService.controller;

import com.myApp.authService.Entity.LoginRequestDTO;
import com.myApp.authService.Entity.LoginResponseDTO;
import com.myApp.authService.constant.ApplicationConstants;
import lombok.RequiredArgsConstructor;
import com.myApp.authService.Entity.UserApp;
import com.myApp.authService.dao.UserRepository;
import com.myApp.authService.utility.JWTTokenUtilities;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final Environment env;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody UserApp userApp) {
        try {
            String hashPwd = passwordEncoder.encode(userApp.getPwd());
            userApp.setPwd(hashPwd);
            UserApp savedUserApp = userRepository.save(userApp);


            if(savedUserApp.getId() > 0){
                return ResponseEntity.status(HttpStatus.CREATED).body("Given user details are successfully registered");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User registration failed");
            }


        } catch (Exception exc) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("An exception occurred while registeration: " + exc.getLocalizedMessage());
        }
    }


    @RequestMapping("/user")
    public UserApp getUserDetailsAfterLogin(Authentication authentication){
        Optional<UserApp> optionalUser = userRepository.findByEmail(authentication.getName());
        return optionalUser.orElse(null);
    }


    @PostMapping("/apiLogin")
    public ResponseEntity<LoginResponseDTO> apiLogin(@RequestBody LoginRequestDTO loginRequest){

        String jwt = "";
        Authentication authentication = UsernamePasswordAuthenticationToken.unauthenticated(loginRequest.username(),
                loginRequest.password());

        Authentication authenticationResponse = authenticationManager.authenticate(authentication);
        if(null!=authentication && authenticationResponse.isAuthenticated()){
            jwt = JWTTokenUtilities.generateToken(env, authenticationResponse);
        }
        return ResponseEntity.status(HttpStatus.OK).header(ApplicationConstants.JWT_HEADER, jwt)
                .body(new LoginResponseDTO(HttpStatus.OK.getReasonPhrase(), jwt));
    }
}

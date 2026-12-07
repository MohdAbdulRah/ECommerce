package org.fitness.ecommerce.controllers;

import lombok.RequiredArgsConstructor;
import org.fitness.ecommerce.models.User;
import org.fitness.ecommerce.requests.UserRegisterRequest;
import org.fitness.ecommerce.responses.GlobalResponse;
import org.fitness.ecommerce.services.MyUserDetailsService;
import org.fitness.ecommerce.services.UserAuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UsersController {
    private final UserAuthService userAuthService;

    @PostMapping("/register")
    public ResponseEntity<GlobalResponse> register(@RequestBody UserRegisterRequest request){
        GlobalResponse response = new GlobalResponse();
        User user = userAuthService.saveUser(request);
        response.setMessage("Successfully Registered New User");
        response.setStatus(1);
        response.setData(user);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<GlobalResponse> login(@RequestBody UserRegisterRequest request){
        GlobalResponse response = new GlobalResponse();
        String auth = userAuthService.login(request);

        response.setMessage("Credentials Generated");
        response.setStatus(1);
        response.setData(auth);
        return new ResponseEntity<>(response,HttpStatus.OK);

    }

}

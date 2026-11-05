package com.bibliotheque.api.controller;


import com.bibliotheque.api.model.User;
import com.bibliotheque.api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/auth")
public class authController {

    private final UserService userService;


    @PostMapping("register")
    public ResponseEntity<Object> register(@RequestBody User user) {
        userService.register(user);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }


    @PostMapping("login")
    public ResponseEntity<Object> login(@RequestBody User user) {
        String token = userService.verify(user);
        return new ResponseEntity<>(token, HttpStatus.OK);
    }
}

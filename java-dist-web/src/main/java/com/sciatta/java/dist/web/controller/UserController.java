package com.sciatta.java.dist.web.controller;

import com.sciatta.java.dist.api.ApiException;
import com.sciatta.java.dist.api.interfaces.UserService;
import com.sciatta.java.dist.api.model.User;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * UserRegistrationController
 */
@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    Boolean registerUser(@RequestBody @Valid User user) throws ApiException {
        return userService.registerUser(user);
    }

    @GetMapping("/get")
    User getUser(@RequestParam("id") Long id) throws ApiException {
        return userService.getUser(id);
    }
}

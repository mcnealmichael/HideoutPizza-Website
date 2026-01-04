package com.hideoutpizza.Controllers;

import java.util.Optional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.hideoutpizza.Models.User;
import com.hideoutpizza.Services.UserService;
import jakarta.websocket.server.PathParam;

@Controller
@RequestMapping("user")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Optional<User>> getUserById(@PathParam("userId") Long userId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.getUserById(userId));
    }

    @PostMapping("createUser")
    public ResponseEntity<Optional<User>> createUser(@RequestBody User newUser) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createAccount(newUser));
    }
}

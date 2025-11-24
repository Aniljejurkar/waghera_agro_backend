package Nimbja.Security.Solutions.WagheraAgro.controller;

import Nimbja.Security.Solutions.WagheraAgro.dto.LoginRequest;
import Nimbja.Security.Solutions.WagheraAgro.dto.LoginResponse;
import Nimbja.Security.Solutions.WagheraAgro.dto.SignUpRequest;
import Nimbja.Security.Solutions.WagheraAgro.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignUpRequest request) {
        return ResponseEntity.ok(userService.registerUser(request));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        String token = userService.loginUser(request);
        return ResponseEntity.ok(new LoginResponse(token, "Login successful"));
    }
}


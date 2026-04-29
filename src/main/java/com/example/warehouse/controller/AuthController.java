
package com.example.warehouse.controller;

import com.example.warehouse.dto.LoginRequest;
import com.example.warehouse.dto.Response;
import com.example.warehouse.dto.UserDTO;
import com.example.warehouse.entity.User;
import com.example.warehouse.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "认证管理", description = "用户登录和注册接口")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    @Operation(summary = "用户登录")
    public ResponseEntity<Response<UserDTO>> login(@Valid @RequestBody LoginRequest request) {
        UserDTO user = userService.login(request);
        return ResponseEntity.ok(Response.success(user));
    }

    @PostMapping("/register")
    @Operation(summary = "用户注册")
    public ResponseEntity<Response<UserDTO>> register(@RequestBody User user) {
        UserDTO created = userService.create(user);
        return ResponseEntity.ok(Response.success("注册成功", created));
    }
}

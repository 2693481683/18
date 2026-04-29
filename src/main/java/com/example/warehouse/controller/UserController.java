
package com.example.warehouse.controller;

import com.example.warehouse.dto.Response;
import com.example.warehouse.dto.UserDTO;
import com.example.warehouse.entity.User;
import com.example.warehouse.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "用户管理", description = "用户信息管理接口")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    @Operation(summary = "获取所有用户")
    public ResponseEntity<Response<List<UserDTO>>> getAllUsers() {
        List<UserDTO> users = userService.getAll();
        return ResponseEntity.ok(Response.success(users));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取用户")
    public ResponseEntity<Response<UserDTO>> getUserById(@PathVariable Long id) {
        UserDTO user = userService.getById(id);
        return ResponseEntity.ok(Response.success(user));
    }

    @PostMapping
    @Operation(summary = "创建用户")
    public ResponseEntity<Response<UserDTO>> createUser(@RequestBody User user) {
        UserDTO created = userService.create(user);
        return ResponseEntity.ok(Response.success("创建成功", created));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新用户")
    public ResponseEntity<Response<UserDTO>> updateUser(@PathVariable Long id, @RequestBody User user) {
        UserDTO updated = userService.update(id, user);
        return ResponseEntity.ok(Response.success("更新成功", updated));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除用户")
    public ResponseEntity<Response<Void>> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.ok(Response.success("删除成功", null));
    }
}

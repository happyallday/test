package com.example.demo.controller;

import com.example.demo.annotation.HasPermission;
import com.example.demo.common.Result;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system")
public class SystemController {

    @GetMapping("/test")
    public Result<String> test() {
        return Result.success("Hello World");
    }

    @HasPermission("user:add")
    @PostMapping("/user/add")
    public Result<String> addUser() {
        return Result.success("User added successfully");
    }

    @HasPermission("user:edit")
    @PostMapping("/user/edit")
    public Result<String> editUser() {
        return Result.success("User edited successfully");
    }

    @HasPermission("user:delete")
    @PostMapping("/user/delete")
    public Result<String> deleteUser() {
        return Result.success("User deleted successfully");
    }

    @HasPermission("user:list")
    @GetMapping("/user/list")
    public Result<String> listUser() {
        return Result.success("User list");
    }

    @HasPermission("admin:access")
    @GetMapping("/admin")
    public Result<String> admin() {
        return Result.success("Admin area");
    }
}

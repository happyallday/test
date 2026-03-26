package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.User;

public interface UserService extends IService<User> {
    User getUserByUsername(String username);

    void addUserRole(Long userId, Long roleId);

    void addRolePermission(Long roleId, Long permissionId);
}

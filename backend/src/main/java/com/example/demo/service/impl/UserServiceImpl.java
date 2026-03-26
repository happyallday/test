package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.Permission;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.mapper.PermissionMapper;
import com.example.demo.mapper.RoleMapper;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final RoleMapper roleMapper;
    private final PermissionMapper permissionMapper;

    @Override
    public User getUserByUsername(String username) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username);
        User user = this.getOne(wrapper);
        if (user != null) {
            loadUserRolesAndPermissions(user);
        }
        return user;
    }

    void loadUserRolesAndPermissions(User user) {
        List<Role> roles = roleMapper.selectRolesByUserId(user.getId());
        user.setRoles(new HashSet<>(roles));

        Set<String> permissions = permissionMapper.selectPermissionsByUserId(user.getId())
                .stream()
                .map(Permission::getCode)
                .collect(Collectors.toSet());
        user.setPermissions(permissions);
    }

    @Override
    @Transactional
    public void addUserRole(Long userId, Long roleId) {
    }
    
    @Override
    @Transactional
    public void addRolePermission(Long roleId, Long permissionId) {
    }
}

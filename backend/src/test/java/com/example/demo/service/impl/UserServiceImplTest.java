package com.example.demo.service.impl;

import com.example.demo.entity.Permission;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.mapper.PermissionMapper;
import com.example.demo.mapper.RoleMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private RoleMapper roleMapper;

    @Mock
    private PermissionMapper permissionMapper;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void shouldAddUserRole() {
        assertDoesNotThrow(() -> userService.addUserRole(1L, 1L));
    }

    @Test
    void shouldAddRolePermission() {
        assertDoesNotThrow(() -> userService.addRolePermission(1L, 1L));
    }

    @Test
    void shouldLoadUserPermissions() {
        Permission perm1 = new Permission();
        perm1.setId(1L);
        perm1.setName("Read");
        perm1.setCode("read");

        Permission perm2 = new Permission();
        perm2.setId(2L);
        perm2.setName("Write");
        perm2.setCode("write");

        when(roleMapper.selectRolesByUserId(1L)).thenReturn(Arrays.asList());
        when(permissionMapper.selectPermissionsByUserId(1L)).thenReturn(Arrays.asList(perm1, perm2));

        User user = new User();
        user.setId(1L);

        userService.loadUserRolesAndPermissions(user);

        assertNotNull(user.getPermissions());
        assertEquals(2, user.getPermissions().size());
        assertTrue(user.getPermissions().contains("read"));
        assertTrue(user.getPermissions().contains("write"));
    }

    @Test
    void shouldLoadUserRoles() {
        Role role1 = new Role();
        role1.setId(1L);
        role1.setName("admin");
        role1.setCode("admin");

        Role role2 = new Role();
        role2.setId(2L);
        role2.setName("user");
        role2.setCode("user");

        when(roleMapper.selectRolesByUserId(1L)).thenReturn(Arrays.asList(role1, role2));
        when(permissionMapper.selectPermissionsByUserId(1L)).thenReturn(Arrays.asList());

        User user = new User();
        user.setId(1L);

        userService.loadUserRolesAndPermissions(user);

        assertNotNull(user.getRoles());
        assertEquals(2, user.getRoles().size());
    }
}

package com.example.demo.security;

import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestPropertySource(properties = {
    "jwt.secret=mySecretKey12345678901234567890123456789012345678901234567890",
    "jwt.expiration=86400000"
})
class JwtUtilsTest {

    @Autowired
    private JwtUtils jwtUtils;

    private String testToken;
    private static final Long TEST_USER_ID = 1L;
    private static final String TEST_USERNAME = "testuser";
    private static final String TEST_ROLES = "admin,user";
    private static final String TEST_PERMISSIONS = "read,write";

    @BeforeEach
    void setUp() {
        testToken = jwtUtils.generateToken(TEST_USER_ID, TEST_USERNAME, TEST_ROLES, TEST_PERMISSIONS);
    }

    @Test
    void shouldGenerateToken() {
        assertNotNull(testToken);
        assertFalse(testToken.isEmpty());
    }

    @Test
    void shouldParseToken() {
        Claims claims = jwtUtils.parseToken(testToken);

        assertNotNull(claims);
        assertEquals(TEST_USERNAME, claims.getSubject());
        Object userId = claims.get("userId");
        assertTrue(userId instanceof Number);
        assertEquals(1, ((Number) userId).intValue());
        assertEquals(TEST_ROLES, claims.get("roles"));
        assertEquals(TEST_PERMISSIONS, claims.get("permissions"));
    }

    @Test
    void shouldGetUsernameFromToken() {
        String username = jwtUtils.getUsernameFromToken(testToken);
        assertEquals(TEST_USERNAME, username);
    }

    @Test
    void shouldReturnFalseWhenTokenIsNotExpired() {
        assertFalse(jwtUtils.isTokenExpired(testToken));
    }

    @Test
    void shouldValidateToken() {
        assertTrue(jwtUtils.validateToken(testToken));
    }

    @Test
    void shouldReturnFalseForInvalidToken() {
        assertFalse(jwtUtils.validateToken("invalid.token.here"));
    }

    @Test
    void shouldReturnFalseForNullToken() {
        assertFalse(jwtUtils.validateToken(null));
    }

    @Test
    void shouldReturnFalseForEmptyToken() {
        assertFalse(jwtUtils.validateToken(""));
    }
}

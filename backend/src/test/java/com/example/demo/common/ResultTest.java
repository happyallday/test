package com.example.demo.common;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ResultTest {

    @Test
    void shouldCreateSuccessResultWithNullData() {
        Result<String> result = Result.success();

        assertNotNull(result);
        assertEquals(200, result.getCode());
        assertEquals("success", result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void shouldCreateSuccessResultWithData() {
        String data = "test data";
        Result<String> result = Result.success(data);

        assertNotNull(result);
        assertEquals(200, result.getCode());
        assertEquals("success", result.getMessage());
        assertEquals(data, result.getData());
    }

    @Test
    void shouldCreateSuccessResultWithIntegerData() {
        Integer data = 123;
        Result<Integer> result = Result.success(data);

        assertNotNull(result);
        assertEquals(200, result.getCode());
        assertEquals("success", result.getMessage());
        assertEquals(data, result.getData());
    }

    @Test
    void shouldCreateErrorResultWithMessage() {
        String errorMessage = "Error occurred";
        Result<String> result = Result.error(errorMessage);

        assertNotNull(result);
        assertEquals(500, result.getCode());
        assertEquals(errorMessage, result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void shouldCreateErrorResultWithCodeAndMessage() {
        Integer code = 404;
        String errorMessage = "Not found";
        Result<String> result = Result.error(code, errorMessage);

        assertNotNull(result);
        assertEquals(code, result.getCode());
        assertEquals(errorMessage, result.getMessage());
        assertNull(result.getData());
    }

    @Test
    void shouldCreateErrorResultWithCustomCode() {
        Integer code = 401;
        String errorMessage = "Unauthorized";
        Result<String> result = Result.error(code, errorMessage);

        assertNotNull(result);
        assertEquals(401, result.getCode());
        assertEquals("Unauthorized", result.getMessage());
    }

    @Test
    void shouldCreateSuccessResultWithObjectData() {
        UserMock user = new UserMock(1L, "testuser", "Test User");
        Result<UserMock> result = Result.success(user);

        assertNotNull(result);
        assertEquals(200, result.getCode());
        assertEquals("success", result.getMessage());
        assertNotNull(result.getData());
        assertEquals(1L, result.getData().getId());
        assertEquals("testuser", result.getData().getUsername());
    }

    static class UserMock {
        private Long id;
        private String username;
        private String nickname;

        public UserMock(Long id, String username, String nickname) {
            this.id = id;
            this.username = username;
            this.nickname = nickname;
        }

        public Long getId() {
            return id;
        }

        public String getUsername() {
            return username;
        }

        public String getNickname() {
            return nickname;
        }
    }
}

package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class loginTest {

    @Test
    void login() {
        // Test case 1: when request is valid
        HttpServletResponse res = null;
        HttpServletRequest req = null;
        UserLoginRequest request = new UserLoginRequest();
        String expectedResponse = "";
        UserInfoController userInfoController = new UserInfoController();
        String actualResponse = userInfoController.login(res, req, request);
        assertEquals(expectedResponse, actualResponse);

        // Test case 2: when request is null
        assertThrows(NullPointerException.class, () -> {
            String actualResponse = userInfoController.login(res, req, null);
        });
    }

    @Test
    void login_invalidPassword() {
        HttpServletResponse res = null;
        HttpServletRequest req = null;
        UserLoginRequest request = new UserLoginRequest();
        request.setPwd("invalidPassword");
        String expectedResponse = "";
        UserInfoController userInfoController = new UserInfoController();
        String actualResponse = userInfoController.login(res, req, request);
        assertEquals(expectedResponse, actualResponse);
    }

    @Test
    void login_successfulLogin() {
        HttpServletResponse res = null;
        HttpServletRequest req = null;
        UserLoginRequest request = new UserLoginRequest();
        request.setPwd("validPassword");
        String expectedResponse = "";
        UserInfoController userInfoController = new UserInfoController();
        String actualResponse = userInfoController.login(res, req, request);
        assertEquals(expectedResponse, actualResponse);
    }

    @Test
    void login_missingRequest() {
        HttpServletResponse res = null;
        HttpServletRequest req = null;
        UserLoginRequest request = new UserLoginRequest();
        String expectedResponse = "";
        UserInfoController userInfoController = new UserInfoController();
        String actualResponse = userInfoController.login(res, req);
        assertEquals(expectedResponse, actualResponse);
    }
}

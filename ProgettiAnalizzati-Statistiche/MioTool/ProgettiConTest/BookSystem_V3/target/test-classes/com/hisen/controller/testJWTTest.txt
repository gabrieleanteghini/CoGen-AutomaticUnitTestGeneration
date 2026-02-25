package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class testJWTTest {

    private UserInfoController userInfoController;

    @Before
    public void setUp() {
        userInfoController = new UserInfoController();
        userInfoController.userInfoService = mock(UserInfoService.class);
    }

    @Test
    public void testTestJWT_Success() {
        HttpServletResponse res = null;
        HttpServletRequest req = null;

        String result = userInfoController.testJWT(res, req);

        assertEquals("成功", result);
    }

    @Test
    public void testTestJWT_Failure() {
        HttpServletResponse res = null;
        HttpServletRequest req = null;

        String result = userInfoController.testJWT(res, req);

        assertEquals("失败", result);
    }

    @Test
    public void testTestJWT_SuccessWithValidJWT() {
        HttpServletRequest req = mock(HttpServletRequest.class);
        when(userInfoService.checkJWT(req)).thenReturn(true);

        String result = userInfoController.testJWT(null, req);

        assertEquals("成功", result);
    }

    @Test
    public void testTestJWT_FailureWithInvalidJWT() {
        HttpServletRequest req = mock(HttpServletRequest.class);
        when(userInfoService.checkJWT(req)).thenReturn(false);

        String result = userInfoController.testJWT(null, req);

        assertEquals("失败", result);
    }
}

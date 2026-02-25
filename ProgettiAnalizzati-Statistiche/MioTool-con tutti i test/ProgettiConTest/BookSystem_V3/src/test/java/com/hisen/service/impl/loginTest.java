package com.hisen.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class loginTest {

    private UserInfoServiceImpl userInfoService;

    @Before
    public void setUp() {
        userInfoService = new UserInfoServiceImpl();
    }

    @Test
    public void testLoginSuccess() {
        UserLoginRequest request = new UserLoginRequest();
        request.setName("test");
        request.setPwd("password");

        UserLoginResponse response = userInfoService.login(request);

        assertNotNull(response);
        assertEquals(CommonEnum.LOGIN_SUCCESS.getCode(), response.getResCode());
        assertEquals(CommonEnum.LOGIN_SUCCESS.getMsg(), response.getResMsg());
        assertNotNull(response.getJwt());
        assertEquals("test", response.getName());
        assertNotNull(response.getUserType());
    }

    @Test
    public void testLoginFailed() {
        UserLoginRequest request = new UserLoginRequest();
        request.setName("test");
        request.setPwd("wrong_password");

        UserLoginResponse response = userInfoService.login(request);

        assertNotNull(response);
        assertEquals(CommonEnum.LOGIN_FAILED.getCode(), response.getResCode());
        assertEquals(CommonEnum.LOGIN_FAILED.getMsg(), response.getResMsg());
        assertNull(response.getJwt());
        assertNull(response.getName());
        assertNull(response.getUserType());
    }

    @Test
    public void testLockedUser() {
        UserLoginRequest request = new UserLoginRequest();
        request.setName("locked_user");
        request.setPwd("password");

        UserLoginResponse response = userInfoService.login(request);

        assertNotNull(response);
        assertEquals(CommonEnum.LOGIN_LOCKED.getCode(), response.getResCode());
        assertEquals(CommonEnum.LOGIN_LOCKED.getMsg(), response.getResMsg());
        assertNull(response.getJwt());
        assertNull(response.getName());
        assertNull(response.getUserType());
    }

    @Test
    public void testLoginWithEmptyUserInfos() {
        UserLoginRequest request = new UserLoginRequest();
        request.setName("non_existing_user");
        request.setPwd("password");

        UserLoginResponse response = userInfoService.login(request);

        assertNotNull(response);
        assertEquals(CommonEnum.LOGIN_FAILED.getCode(), response.getResCode());
        assertEquals(CommonEnum.LOGIN_FAILED.getMsg(), response.getResMsg());
        assertNull(response.getJwt());
        assertNull(response.getName());
        assertNull(response.getUserType());
    }

    @Test
    public void testLoginWithNullUserInfos() {
        UserLoginRequest request = new UserLoginRequest();
        request.setName(null);
        request.setPwd("password");

        UserLoginResponse response = userInfoService.login(request);

        assertNotNull(response);
        assertEquals(CommonEnum.LOGIN_FAILED.getCode(), response.getResCode());
        assertEquals(CommonEnum.LOGIN_FAILED.getMsg(), response.getResMsg());
        assertNull(response.getJwt());
        assertNull(response.getName());
        assertNull(response.getUserType());

    }

    @Test
    public void testLoginWithLockedUser() {
        UserLoginRequest request = new UserLoginRequest();
        request.setName("locked_user");
        request.setPwd("password");

        UserLoginResponse response = userInfoService.login(request);

        assertNotNull(response);
        assertEquals(CommonEnum.LOGIN_LOCKED.getCode(), response.getResCode());
        assertEquals(CommonEnum.LOGIN_LOCKED.getMsg(), response.getResMsg());
        assertNull(response.getJwt());
        assertNull(response.getName());
        assertNull(response.getUserType());
    }
}

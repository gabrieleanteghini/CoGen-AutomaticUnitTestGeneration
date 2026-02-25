package com.hisen.bean.request;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setPwdTest {

    private UserLoginRequest userLoginRequest;

    @Before
    public void setUp() {
        userLoginRequest = new UserLoginRequest();
    }

    @Test
    public void testSetPwd() {
        String pwd = "password";
        userLoginRequest.setPwd(pwd);
        assertEquals(pwd, userLoginRequest.getPwd());
    }
}

package com.hisen.bean.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getJwtTest {

    private UserLoginResponse userLoginResponse;

    @Before
    public void setup() {
        userLoginResponse = new UserLoginResponse();
    }

    @Test
    public void testGetJwt() {
        String jwt = "testJwt";
        userLoginResponse.setJwt(jwt);
        assertEquals(jwt, userLoginResponse.getJwt());
    }
}

package com.hisen.bean.request;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class toStringTest {

    @Test
    public void testToString() {
        UserLoginRequest user = new UserLoginRequest();
        user.setName("John");
        user.setPwd("password");

        String expected = "UserLoginRequest{name='John', pwd='password'}";
        String actual = user.toString();

        assertEquals(expected, actual);
    }
}

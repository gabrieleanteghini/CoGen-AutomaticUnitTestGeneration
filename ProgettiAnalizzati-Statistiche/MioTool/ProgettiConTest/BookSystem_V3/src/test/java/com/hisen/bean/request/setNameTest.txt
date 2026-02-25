package com.hisen.bean.request;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setNameTest {

    UserLoginRequest userLoginRequest;

    @Before
    void setUp() {
        userLoginRequest = new UserLoginRequest();
    }

    @Test
    void testSetName() {
        String name = "John";
        userLoginRequest.setName(name);
        assertEquals(name, userLoginRequest.getName());
    }

    @Test
    void testSetNameWithNull() {
        String name = null;
        userLoginRequest.setName(name);
        assertNull(userLoginRequest.getName());
    }

    @Test
    void testSetNameWithEmptyString() {
        String name = "";
        userLoginRequest.setName(name);
        assertEquals(name, userLoginRequest.getName());
    }

    @Test
    void testSetNameWithWhitespace() {
        String name = "  John  ";
        String expectedTrimmedName = "John";
        userLoginRequest.setName(name);
        assertEquals(expectedTrimmedName, userLoginRequest.getName());
    }
}

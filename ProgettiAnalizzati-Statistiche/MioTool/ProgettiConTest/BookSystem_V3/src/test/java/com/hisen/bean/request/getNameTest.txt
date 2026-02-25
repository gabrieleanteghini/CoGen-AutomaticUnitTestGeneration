package com.hisen.bean.request;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getNameTest {

    private UserLoginRequest userLoginRequest;

    @Before
    public void setUp() {
        userLoginRequest = new UserLoginRequest();
    }

    @Test
    public void testGetName() {
        assertNull(userLoginRequest.getName());

        String name = "John";
        userLoginRequest.setName(name);
        assertEquals(name, userLoginRequest.getName());

        String newName = "Alice";
        userLoginRequest.setName(newName);
        assertEquals(newName, userLoginRequest.getName());
    }
}

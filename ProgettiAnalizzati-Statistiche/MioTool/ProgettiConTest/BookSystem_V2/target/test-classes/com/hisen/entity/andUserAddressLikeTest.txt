package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressLikeTest {

    @Test
    public void testAndUserAddressLike() {
        UserExample example = new UserExample();
        String value = "sample value";
        Criteria result = example.andUserAddressLike(value);
        assertNotNull(result);
        // add additional assertions or verification if necessary
    }
}

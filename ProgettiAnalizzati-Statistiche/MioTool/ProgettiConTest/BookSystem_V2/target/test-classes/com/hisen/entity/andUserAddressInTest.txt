package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressInTest {

    @Test
    public void testAndUserAddressIn() {
        UserExample userExample = new UserExample();
        List<String> values = Arrays.asList("address1", "address2");
        
        Criteria result = userExample.andUserAddressIn(values);
        
        assertNotNull(result);
        // Add more assertions if needed
    }
}

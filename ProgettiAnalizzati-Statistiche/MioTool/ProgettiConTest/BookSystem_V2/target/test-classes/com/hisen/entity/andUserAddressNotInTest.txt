package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressNotInTest {

    private UserExample userExample;

    @Before
    public void setUp() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserAddressNotIn() {
        List<String> values = Arrays.asList("address1", "address2", "address3");
        Criteria result = userExample.andUserAddressNotIn(values);
        assertNotNull(result);
        // Add your assertions here
    }
}

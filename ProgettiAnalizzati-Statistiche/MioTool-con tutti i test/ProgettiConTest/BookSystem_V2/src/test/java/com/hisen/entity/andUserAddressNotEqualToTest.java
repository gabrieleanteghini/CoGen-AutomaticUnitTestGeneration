package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserAddressNotEqualToTest {

    @Test
    public void testAndUserAddressNotEqualTo() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserAddressNotEqualTo("test");
        
        assertNotNull(criteria);
        assertEquals("user_address <>", criteria.getField());
        assertEquals("test", criteria.getValue());
        assertEquals("userAddress", criteria.getProperty());
    }
}

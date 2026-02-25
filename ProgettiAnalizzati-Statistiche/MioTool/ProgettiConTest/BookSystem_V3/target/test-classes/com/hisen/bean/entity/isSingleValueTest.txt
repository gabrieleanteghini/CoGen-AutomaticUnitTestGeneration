package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class isSingleValueTest {
    
    @Test
    public void testIsSingleValue() {
        // Test case 1
        UserInfoExample example1 = new UserInfoExample();
        boolean result1 = example1.isSingleValue();
        assertFalse(result1);
        
        // Test case 2
        UserInfoExample example2 = new UserInfoExample();
        example2.setSingleValue(true);
        boolean result2 = example2.isSingleValue();
        assertTrue(result2);
    }
}

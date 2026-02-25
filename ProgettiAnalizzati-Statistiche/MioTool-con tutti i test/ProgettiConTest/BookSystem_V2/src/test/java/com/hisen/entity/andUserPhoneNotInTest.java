package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserPhoneNotInTest {
    
    @Test
    void testAndUserPhoneNotIn() {
        UserExample userExample = new UserExample();
        
        // Test case 1: values is null
        assertDoesNotThrow(() -> {
            userExample.andUserPhoneNotIn(null);
        });
        
        // Test case 2: values is empty
        assertDoesNotThrow(() -> {            
            userExample.andUserPhoneNotIn(new ArrayList<>());
        });
        
        // Test case 3: values contains elements
        List<String> values = Arrays.asList("1234567890", "0987654321");
        Criteria criteria = userExample.andUserPhoneNotIn(values);
        
        // verify
        assertNotNull(criteria);
    }
}

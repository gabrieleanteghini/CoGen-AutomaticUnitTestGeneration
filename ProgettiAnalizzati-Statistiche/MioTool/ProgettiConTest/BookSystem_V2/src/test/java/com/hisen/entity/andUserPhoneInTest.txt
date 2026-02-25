package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserPhoneInTest {

    @Test
    public void testAndUserPhoneIn() {
        UserExample example = new UserExample();
        List<String> values = new ArrayList<>();
        values.add("123456");
        values.add("789012");
        
        Criteria result = example.andUserPhoneIn(values);
        
        // Assert statements
        assertNotNull(result);
        // Add more assert statements if needed
    }

}

package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andNameLessThanTest {

    @Test
    public void testAndNameLessThan() {
        UserInfoExample example = new UserInfoExample();
        Criteria result = example.andNameLessThan("test");
        
        assertNotNull(result);
        // Add assertions for any expected behavior of the method
        // For example, if the method should add a criterion to the example object
        
    }
}

package com.hisen.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class andUserIdGreaterThanTest {

    @Test
    public void testAndUserIdGreaterThan() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserIdGreaterThan(10);
        
        assertNotNull(criteria);
        // Add more assertions as needed
    }
}

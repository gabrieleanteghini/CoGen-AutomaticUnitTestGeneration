package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserStateBetweenTest {

    @Test
    public void testAndUserStateBetween() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andUserStateBetween(10, 20);

        assertNotNull(criteria);
        // Add your assertions here
        
        // Example assertions:
        // assertEquals("user_state between", criteria.getCriterion());
        // assertEquals(10, criteria.getValue1());
        // assertEquals(20, criteria.getValue2());
        // assertEquals("userState", criteria.getField());
    }
}

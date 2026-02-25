package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andUserStateEqualToTest {

    @Test
    public void testAndUserStateEqualTo() {
        // your code
        // add your test code here
        // for example:
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andUserStateEqualTo(5);
        
        // assert statements
        assertNotNull(criteria);
        // add more assertions if needed
    }

}

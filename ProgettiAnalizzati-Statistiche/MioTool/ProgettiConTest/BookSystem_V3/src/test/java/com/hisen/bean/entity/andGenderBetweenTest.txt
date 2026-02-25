package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andGenderBetweenTest {

    @Test
    public void testAndGenderBetween() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andGenderBetween(1, 10);
        
        // assertions
        assertNotNull(criteria);
        // add more assertions if needed
    }

}

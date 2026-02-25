package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andNameEqualToTest {

    @Test
    public void testAndNameEqualTo() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andNameEqualTo("John");
        
        assertNotNull(criteria);
        assertEquals("name =", criteria.getCriterion());
        assertEquals("John", criteria.getValue());
        assertEquals("name", criteria.getProperty());
    }

}

package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserTypeGreaterThanOrEqualToTest {
    
    @Test
    public void testAndUserTypeGreaterThanOrEqualTo() {
        // Given
        UserInfoExample example = new UserInfoExample();
        Integer value = 5;
        String expectedCriterion = "user_type >= 5";
        
        // When
        Criteria criteria = example.andUserTypeGreaterThanOrEqualTo(value);
        
        // Then
        assertNotNull(criteria);
        assertEquals(expectedCriterion, criteria.getCriterion());
        assertEquals(example, criteria.getParent());
    }
}

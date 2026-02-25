package com.hisen.bean.entity;

// import necessary packages
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andIdGreaterThanTest {
    
    @Test
    public void testAndIdGreaterThan() {
        UserInfoExample.Criteria criteria = new UserInfoExample().andIdGreaterThan(10);
        assertEquals("id >", criteria.getCriterion(), "Test failed for id >");
        assertEquals(10, criteria.getValue(), "Test failed for value");
        assertEquals("id", criteria.getProperty(), "Test failed for property");
    }
}

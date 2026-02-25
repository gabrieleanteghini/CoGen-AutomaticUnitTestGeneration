package com.hisen.entity;

// your code
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserIdLessThanTest {

    @Test
    public void testAndUserIdLessThan() {
        UserExample example = new UserExample();
        Criteria criteria = example.andUserIdLessThan(10);
        
        // Assertions or verifications
        assertNotNull(criteria);
        // additional assertions or verifications
    }
}

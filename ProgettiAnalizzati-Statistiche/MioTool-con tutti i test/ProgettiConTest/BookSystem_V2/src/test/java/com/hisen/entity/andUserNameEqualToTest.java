package com.hisen.entity;

// imports
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameEqualToTest {

    @Test
    public void testAndUserNameEqualTo() {
        // initialize 
        UserExample.Criteria criteria = new UserExample.Criteria();
        
        // call method
        criteria.andUserNameEqualTo("test");
        
        // assertions
        assertNotNull(criteria);
        // add additional assertions if needed
        // ...
    }
}

package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

package com.hisen.entity;

public class andUserNameNotEqualToTest {
    
    @Test
    public void testAndUserNameNotEqualTo() {
        UserExample example = new UserExample();
        Criteria criteria = example.andUserNameNotEqualTo("test");
        
        // Assertion statements
        // Modify the assertions as per your requirement
        
        // Example:
        // assertEquals("user_name <>", criteria.getProperty());
        // assertEquals("test", criteria.getValue());
        // assertEquals("userName", criteria.getColumn());
    }
    
}

package com.hisen.entity;

import org.junit.jupiter.api.Test;
import com.hisen.entity.UserExample.Criteria;
import static org.junit.jupiter.api.Assertions.*;

public class andUserNameIsNullTest {
    
    @Test
    public void testAndUserNameIsNull() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserNameIsNull();
        
        assertNotNull(criteria); // check if criteria is not null
        
        // add more assertions if needed
        
    }
}

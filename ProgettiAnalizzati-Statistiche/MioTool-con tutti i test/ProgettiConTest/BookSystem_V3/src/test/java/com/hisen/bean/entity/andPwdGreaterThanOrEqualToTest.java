package com.hisen.bean.entity;

//import statements
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andPwdGreaterThanOrEqualToTest {

    @Test
    public void testAndPwdGreaterThanOrEqualTo() {
        // Test case 1
        Criteria criteria = new UserInfoExample().andPwdGreaterThanOrEqualTo("password");
        assertNotNull(criteria);
        // add assertions here
        
        // Test case 2
        criteria = new UserInfoExample().andPwdGreaterThanOrEqualTo("abc");
        assertNotNull(criteria);
        // add assertions here
        
        // Test case 3
        criteria = new UserInfoExample().andPwdGreaterThanOrEqualTo("");
        assertNotNull(criteria);
        // add assertions here
    }
}

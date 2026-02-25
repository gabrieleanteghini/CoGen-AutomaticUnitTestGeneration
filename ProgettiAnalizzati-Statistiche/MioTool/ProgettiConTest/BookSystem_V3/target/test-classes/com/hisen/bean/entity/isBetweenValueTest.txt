package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class isBetweenValueTest {

    @Test
    public void testIsBetweenValue() {
        UserInfoExample userInfoExample = new UserInfoExample();
        
        boolean result = userInfoExample.isBetweenValue();
        
        assertNotNull(result);
        // Add additional assertions below if necessary
    }
}

package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class andLastTimeBetweenTest {
    private UserInfoExample userInfoExample = new UserInfoExample();

    @Test
    public void testAndLastTimeBetween() {
        Date value1 = new Date(); // Initialize date object
        Date value2 = new Date(); // Initialize date object

        Criteria result = userInfoExample.andLastTimeBetween(value1, value2);

        assertNotNull(result);
        assertEquals(userInfoExample, result);
       
        value1 = new Date(); // Initialize date object
        value2 = new Date(); // Initialize date object

        result = userInfoExample.andLastTimeBetween(value1, value2);

        assertNotNull(result);
        assertEquals(userInfoExample, result);

        // Test case 3: value1 is null
        value1 = null;
        value2 = new Date(); // Initialize date object

        result = userInfoExample.andLastTimeBetween(value1, value2);

        assertNotNull(result);
        assertEquals(userInfoExample, result);

        // Test case 4: value2 is null
        value1 = new Date(); // Initialize date object
        value2 = null;

        result = userInfoExample.andLastTimeBetween(value1, value2);

        assertNotNull(result);
        assertEquals(userInfoExample, result);

        // Test case 5: value1 is after value2
        value1 = new Date(System.currentTimeMillis() + 1000); // Initialize date object with future date
        value2 = new Date(); // Initialize date object

        result = userInfoExample.andLastTimeBetween(value1, value2);

        assertNotNull(result);
        assertEquals(userInfoExample, result);

        // Test case 6: value1 and value2 are the same
        value1 = new Date(); // Initialize date object
        value2 = new Date(value1.getTime()); // Initialize date object with same time value as value1

        result = userInfoExample.andLastTimeBetween(value1, value2);

        assertNotNull(result);
        assertEquals(userInfoExample, result);
    }
}

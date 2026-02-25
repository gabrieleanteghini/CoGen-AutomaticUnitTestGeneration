package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUpdateTimeLessThanOrEqualToTest {

    @Test
    public void testAndUpdateTimeLessThanOrEqualTo() {
        UserInfoExample example = new UserInfoExample();

        Criteria result = example.andUpdateTimeLessThanOrEqualTo(new Date());

        assertNotNull(result);
        // additional assertions for the method can be added here
    }

    @Test
    public void testAndUpdateTimeLessThanOrEqualTo_NullValue() {
        UserInfoExample example = new UserInfoExample();

        Criteria result = example.andUpdateTimeLessThanOrEqualTo(null);

        assertNotNull(result);
        // additional assertions for the method can be added here
    }

    @Test
    public void testAndUpdateTimeLessThanOrEqualTo_FutureDate() {
        UserInfoExample example = new UserInfoExample();
        Date futureDate = new Date(System.currentTimeMillis() + 86400000); // Add one day

        Criteria result = example.andUpdateTimeLessThanOrEqualTo(futureDate);

        assertNotNull(result);
        // additional assertions for the method can be added here
    }

    @Test
    public void testAndUpdateTimeLessThanOrEqualTo_PastDate() {
        UserInfoExample example = new UserInfoExample();
        Date pastDate = new Date(System.currentTimeMillis() - 86400000); // Subtract one day

        Criteria result = example.andUpdateTimeLessThanOrEqualTo(pastDate);

        assertNotNull(result);
        // additional assertions for the method can be added here
    }
}

package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andUserNameIsNotNullTest {

    @Test
    public void testAndUserNameIsNotNull() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserNameIsNotNull();

        // Assert that the returned value is of type Criteria
        assertTrue(criteria instanceof Criteria);

        // You can add more assertions here to verify the behavior of the method
        // For example, you can check the internal state of the Criteria object
        // or verify that a certain criterion is added correctly

        // ...
    }
}

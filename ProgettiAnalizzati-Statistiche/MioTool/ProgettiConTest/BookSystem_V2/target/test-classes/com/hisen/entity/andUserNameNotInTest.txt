package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

public class andUserNameNotInTest {

    private UserExample userExample;

    @Before
    public void setup() {
        userExample = new UserExample();
    }

    @Test
    public void testAndUserNameNotIn() {
        List<String> values = new ArrayList<>();
        values.add("John");
        values.add("Doe");

        Criteria criteria = userExample.andUserNameNotIn(values);

        assertNotNull(criteria);
        // Add your assertions here for the expected behavior of the method
    }
}

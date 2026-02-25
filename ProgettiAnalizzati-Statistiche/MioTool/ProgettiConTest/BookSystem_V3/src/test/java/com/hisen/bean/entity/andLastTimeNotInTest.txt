package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class andLastTimeNotInTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setup() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndLastTimeNotIn() {
        List<Date> values = new ArrayList<>();
        values.add(new Date());

        Criteria result = userInfoExample.andLastTimeNotIn(values);

        assertNotNull(result);
    }

    @Test
    public void testAndLastTimeNotIn_NullValues() {
        List<Date> values = null;

        Criteria result = userInfoExample.andLastTimeNotIn(values);

        assertNotNull(result);
    }

    @Test
    public void testAndLastTimeNotIn_EmptyValues() {
        List<Date> values = new ArrayList<>();

        Criteria result = userInfoExample.andLastTimeNotIn(values);

        assertNotNull(result);
    }
}

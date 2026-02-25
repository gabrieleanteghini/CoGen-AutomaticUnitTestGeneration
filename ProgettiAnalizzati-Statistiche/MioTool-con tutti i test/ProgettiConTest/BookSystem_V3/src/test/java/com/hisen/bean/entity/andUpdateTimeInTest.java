package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.*;

public class andUpdateTimeInTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndUpdateTimeIn() {
        List<Date> values = new ArrayList<>();
        
        Criteria result = userInfoExample.andUpdateTimeIn(values);

        // add assertions here

    }

    @Test
    void testAndUpdateTimeIn_emptyList() {
        List<Date> values = new ArrayList<>();

        Criteria result = userInfoExample.andUpdateTimeIn(values);

        assertEquals(0, result.getCriteria().size());
    }

    @Test
    void testAndUpdateTimeIn_nullValues() {
        List<Date> values = null;

        Criteria result = userInfoExample.andUpdateTimeIn(values);

        assertEquals(0, result.getCriteria().size());
    }

    @Test
    void testAndUpdateTimeIn_singleValue() {
        List<Date> values = Collections.singletonList(new Date());

        Criteria result = userInfoExample.andUpdateTimeIn(values);

        assertEquals(1, result.getCriteria().size());
    }

    @Test
    void testAndUpdateTimeIn_multipleValues() {
        List<Date> values = Arrays.asList(new Date(), new Date());

        Criteria result = userInfoExample.andUpdateTimeIn(values);

        assertEquals(1, result.getCriteria().size());
    }
}

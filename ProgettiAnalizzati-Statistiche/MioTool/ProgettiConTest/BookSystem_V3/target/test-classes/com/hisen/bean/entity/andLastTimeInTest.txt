package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Date;
import java.util.Arrays;
import java.util.List;
import java.util.Collections;

public class andLastTimeInTest {
    @Test
    public void testAndLastTimeIn() {
        UserInfoExample example = new UserInfoExample();
        List<Date> values = Arrays.asList(new Date(), new Date());
        UserInfoExample.Criteria result = example.andLastTimeIn(values);
        assertNotNull(result);
        // Add additional assertions here if needed
    }

    @Test
    public void testAndLastTimeIn_NullList() {
        UserInfoExample example = new UserInfoExample();
        List<Date> values = null;
        assertThrows(NullPointerException.class, () -> {
            example.andLastTimeIn(values);
        });
    }

    @Test
    public void testAndLastTimeIn_EmptyList() {
        UserInfoExample example = new UserInfoExample();
        List<Date> values = Collections.emptyList();
        UserInfoExample.Criteria result = example.andLastTimeIn(values);
        assertNotNull(result);
        assertEquals(0, result.getLastCriteria().size());
    }

    @Test
    public void testAndLastTimeIn_SingleValue() {
        UserInfoExample example = new UserInfoExample();
        Date value = new Date();
        List<Date> values = Collections.singletonList(value);
        UserInfoExample.Criteria result = example.andLastTimeIn(values);
        assertNotNull(result);
        assertEquals(1, result.getLastCriteria().size());
        assertEquals(value, result.getLastCriteria().get(0).getValue());
        assertEquals("last_time in", result.getLastCriteria().get(0).getCondition());
        assertEquals("lastTime", result.getLastCriteria().get(0).getTypeHandler());
    }

    @Test
    public void testAndLastTimeIn_MultipleValues() {
        UserInfoExample example = new UserInfoExample();
        List<Date> values = Arrays.asList(new Date(), new Date(), new Date());
        UserInfoExample.Criteria result = example.andLastTimeIn(values);
        assertNotNull(result);
        assertEquals(values.size(), result.getLastCriteria().size());
        for (int i = 0; i < values.size(); i++) {
            assertEquals(values.get(i), result.getLastCriteria().get(i).getValue());
            assertEquals("last_time in", result.getLastCriteria().get(i).getCondition());
            assertEquals("lastTime", result.getLastCriteria().get(i).getTypeHandler());
        }
    }
}

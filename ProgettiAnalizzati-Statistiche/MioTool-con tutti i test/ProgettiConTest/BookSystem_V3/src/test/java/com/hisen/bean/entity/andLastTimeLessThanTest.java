package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;
import java.util.List;

public class andLastTimeLessThanTest {
    private UserInfoExample example;
    
    @Before
    public void setUp() {
        example = new UserInfoExample();
    }
    
    @Test
    public void testAndLastTimeLessThan() {
        Date value = new Date(); // Set your desired date value
        
        Criteria result = example.andLastTimeLessThan(value);
        
        assertNotNull(result);
        // Add your additional assertions here
    }
    
    @Test
    public void testAndLastTimeLessThan_ValueEqualToLastTime() {
        Date value = new Date(); // Set your desired date value
        example.andLastTimeLessThan(value);
        
        List<Criterion> criteria = example.getOredCriteria().get(0).getAllCriteria();
        assertEquals(1, criteria.size());
        
        Criterion criterion = criteria.get(0);
        assertEquals("last_time <", criterion.getCondition());
        assertEquals(value, criterion.getValue());
        assertEquals("lastTime", criterion.getProperty());
    }
    
    @Test
    public void testAndLastTimeLessThan_ValueGreaterThanLastTime() {
        Date value = new Date(); // Set your desired date value
        example.andLastTimeLessThan(value);
        
        List<Criterion> criteria = example.getOredCriteria().get(0).getAllCriteria();
        assertEquals(1, criteria.size());
        
        Criterion criterion = criteria.get(0);
        assertEquals("last_time <", criterion.getCondition());
        assertEquals(value, criterion.getValue());
        assertEquals("lastTime", criterion.getProperty());
    }
    
    @Test
    public void testAndLastTimeLessThan_ValueIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            example.andLastTimeLessThan(null);
        });
    }
    
    @Test
    public void testAndLastTimeLessThan_MultipleCalls() {
        Date value1 = new Date(); // Set your desired date value
        Date value2 = new Date(); // Set your desired date value
        example.andLastTimeLessThan(value1).andLastTimeLessThan(value2);
        
        List<Criterion> criteria = example.getOredCriteria().get(0).getAllCriteria();
        assertEquals(2, criteria.size());
        
        Criterion criterion1 = criteria.get(0);
        assertEquals("last_time <", criterion1.getCondition());
        assertEquals(value1, criterion1.getValue());
        assertEquals("lastTime", criterion1.getProperty());
        
        Criterion criterion2 = criteria.get(1);
        assertEquals("last_time <", criterion2.getCondition());
        assertEquals(value2, criterion2.getValue());
        assertEquals("lastTime", criterion2.getProperty());
    }
}

package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.*;

public class andCreateTimeNotBetweenTest {

    private UserInfoExample userInfoExample;

    @Before
    public void setUp() {
        userInfoExample = new UserInfoExample();
    }

    @Test
    public void testAndCreateTimeNotBetween() {
        // Test case 1
        Date value1 = new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime();
        Date value2 = new GregorianCalendar(2020, Calendar.JANUARY, 31).getTime();
        Criteria criteria = userInfoExample.andCreateTimeNotBetween(value1, value2);
        assertNotNull(criteria);
        
        // Test case 2
        value1 = new GregorianCalendar(2020, Calendar.FEBRUARY, 1).getTime();
        value2 = new GregorianCalendar(2020, Calendar.FEBRUARY, 28).getTime();
        criteria = userInfoExample.andCreateTimeNotBetween(value1, value2);
        assertNotNull(criteria);
        
        // Test case 3
        value1 = new GregorianCalendar(2020, Calendar.MARCH, 1).getTime();
        value2 = new GregorianCalendar(2020, Calendar.MARCH, 31).getTime();
        criteria = userInfoExample.andCreateTimeNotBetween(value1, value2);
        assertNotNull(criteria);
        
        // Test case 4: Edge case with same dates
        value1 = new GregorianCalendar(2020, Calendar.APRIL, 1).getTime();
        value2 = new GregorianCalendar(2020, Calendar.APRIL, 1).getTime();
        criteria = userInfoExample.andCreateTimeNotBetween(value1, value2);
        assertNotNull(criteria);
        
        // Test case 5: Random dates 
        value1 = new GregorianCalendar(2020, Calendar.JUNE, 15).getTime();
        value2 = new GregorianCalendar(2020, Calendar.JULY, 15).getTime();
        criteria = userInfoExample.andCreateTimeNotBetween(value1, value2);
        assertNotNull(criteria);
    }
}

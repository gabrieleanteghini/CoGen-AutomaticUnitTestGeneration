package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.util.Date;

public class andUpdateTimeLessThanTest {
    
    @Test
    public void testAndUpdateTimeLessThan() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andUpdateTimeLessThan(new Date());
        
        assertNotNull(criteria);
    }
    
    @Test
    public void testAndUpdateTimeLessThan_NullDate() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andUpdateTimeLessThan(null);
        
        assertNotNull(criteria);
    }
    
    @Test
    public void testAndUpdateTimeLessThan_EqualDate() {
        UserInfoExample example = new UserInfoExample();
        Date now = new Date();
        Criteria criteria = example.andUpdateTimeLessThan(now);
        
        assertNotNull(criteria);
    }
    
    @Test
    public void testAndUpdateTimeLessThan_GreaterDate() {
        UserInfoExample example = new UserInfoExample();
        Date futureDate = new Date(System.currentTimeMillis() + 10000);
        Criteria criteria = example.andUpdateTimeLessThan(futureDate);
        
        assertNotNull(criteria);
    }
}

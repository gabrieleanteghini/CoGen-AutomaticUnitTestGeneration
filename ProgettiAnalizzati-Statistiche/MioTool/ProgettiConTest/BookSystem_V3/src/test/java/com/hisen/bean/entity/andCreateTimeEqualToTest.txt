package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Date;

public class andCreateTimeEqualToTest {

    @Test
    public void testAndCreateTimeEqualTo() {
        UserInfoExample example = new UserInfoExample();
        Criteria criteria = example.andCreateTimeEqualTo(new Date());

        assertNotNull(criteria);
        // Add more assertions if needed
    }

    @Test
    public void testAndCreateTimeEqualToWithNullValue() {
        UserInfoExample example = new UserInfoExample();

        Criteria criteria = example.andCreateTimeEqualTo(null);

        assertNotNull(criteria);
        // Add more assertions if needed
    }

    @Test
    public void testAndCreateTimeEqualToWithDifferentValue() {
        UserInfoExample example = new UserInfoExample();
        Date value = new Date(1234567890L); // Some specific date value

        Criteria criteria = example.andCreateTimeEqualTo(value);

        assertNotNull(criteria);
        // Add more assertions if needed
    }

    @Test
    public void testAndCreateTimeEqualToWithExistingValue() {
        UserInfoExample example = new UserInfoExample();
        Date value = new Date(); // Current date and time

        Criteria criteria = example.andCreateTimeEqualTo(value);

        assertNotNull(criteria);
        // Add more assertions if needed
    }
}

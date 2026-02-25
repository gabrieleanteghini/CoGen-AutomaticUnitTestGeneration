package com.hisen.bean.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.bouncycastle.util.Arrays;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.AppointmentExample.Criteria;

public class andAgeInTest {

    @Test
    public void testAndAgeIn() {
        UserInfoExample example = new UserInfoExample();
        List<Integer> values = Arrays.asList(25, 30, 35);
        Criteria criteria = example.andAgeIn(values);
        assertNotNull(criteria);
        // add assertions here
    }
}

package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.AppointmentExample.Criteria;
import com.hisen.entity.Book;

public class andUserPhoneNotLikeTest {

    @Test
    public void testAndUserPhoneNotLike() {
        UserExample userExample = new UserExample();
        Criteria criteria = userExample.andUserPhoneNotLike("123");

        assertNotNull(criteria);

        // Add additional assertions here if necessary

    }

}

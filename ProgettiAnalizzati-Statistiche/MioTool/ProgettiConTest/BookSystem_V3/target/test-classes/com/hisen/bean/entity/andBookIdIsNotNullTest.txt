package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andBookIdIsNotNullTest {

    @Test
    public void testAndBookIdIsNotNull() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        criteria.andBookIdIsNotNull();
        // Add your assertions here
    }
}

package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andRealReturnTimeIsNullTest {

    @Test
    public void testAndRealReturnTimeIsNull() {
        AppointmentExample example = new AppointmentExample();
        Criteria criteria = example.andRealReturnTimeIsNull();
        assertNotNull(criteria);
        // Add more assertions if needed
    }
}

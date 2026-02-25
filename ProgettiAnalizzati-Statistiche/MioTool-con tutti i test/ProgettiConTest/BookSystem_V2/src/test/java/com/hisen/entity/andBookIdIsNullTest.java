package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andBookIdIsNullTest {

    @Test
    public void testAndBookIdIsNull() {
        AppointmentExample.Criteria criteria = new AppointmentExample().andBookIdIsNull();
        // Add assertions here
    }

}

package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Date;
import java.util.List;

public class andExpectReturnTimeNotInTest {

    @Test
    public void testAndExpectReturnTimeNotIn() {
        AppointmentExample example = new AppointmentExample();
        List<Date> values = List.of(new Date(), new Date());
        criteria = example.andExpectReturnTimeNotIn(values);
        // Add assertions here
    }
}

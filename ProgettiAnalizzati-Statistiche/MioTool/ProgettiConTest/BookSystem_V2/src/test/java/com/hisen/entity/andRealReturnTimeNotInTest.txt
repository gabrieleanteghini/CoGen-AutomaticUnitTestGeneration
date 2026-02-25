package com.hisen.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.*;

public class andRealReturnTimeNotInTest {

    @Test
    public void testAndRealReturnTimeNotIn() {
        AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
        List<Date> values = new ArrayList<>();
        values.add(new Date());
        criteria.andRealReturnTimeNotIn(values);
        // Your assertion code here
    }
}

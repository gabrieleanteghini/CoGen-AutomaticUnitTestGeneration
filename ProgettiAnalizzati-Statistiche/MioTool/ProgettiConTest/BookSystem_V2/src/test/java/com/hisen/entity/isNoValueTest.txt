package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class isNoValueTest {

    @Test
    public void testIsNoValue() {
        AppointmentExample appointmentExample = new AppointmentExample();
        boolean result = appointmentExample.isNoValue();
        assertFalse(result);
    }

}

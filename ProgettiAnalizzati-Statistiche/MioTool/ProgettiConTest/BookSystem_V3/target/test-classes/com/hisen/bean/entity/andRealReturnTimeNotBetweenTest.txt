package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.util.Date;

public class andRealReturnTimeNotBetweenTest {

    @Test
    public void testAndRealReturnTimeNotBetween() {
        // Arrange
        AppointmentExample example = new AppointmentExample();
        Date value1 = new Date();
        Date value2 = new Date();

        // Act
        Criteria result = example.andRealReturnTimeNotBetween(value1, value2);

        // Assert
        assertSame(example, result);
        assertNotNull(result.getCriteria());
        assertEquals("real_return_time not between", result.getCriteria().get(0).getCondition());
        assertEquals(value1, result.getCriteria().get(0).getValue());
        assertEquals(value2, result.getCriteria().get(0).getSecondValue());
        assertEquals("realReturnTime", result.getCriteria().get(0).getTypeHandler());
    }
}

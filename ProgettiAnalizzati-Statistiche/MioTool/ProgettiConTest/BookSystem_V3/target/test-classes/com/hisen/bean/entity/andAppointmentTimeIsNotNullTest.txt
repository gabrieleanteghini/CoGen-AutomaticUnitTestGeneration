package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class andAppointmentTimeIsNotNullTest {

	@Test
	void testAndAppointmentTimeIsNotNull() {
		AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
		AppointmentExample.Criteria result = criteria.andAppointmentTimeIsNotNull();
		
		assertEquals(criteria, result);
		String expected = "appointment_time is not null";
		assertEquals(expected, criteria.getCriterion());
	}

}

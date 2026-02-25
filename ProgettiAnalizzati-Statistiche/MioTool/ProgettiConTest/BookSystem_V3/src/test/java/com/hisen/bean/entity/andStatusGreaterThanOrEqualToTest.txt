package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andStatusGreaterThanOrEqualToTest {

   @Test
   public void testAndStatusGreaterThanOrEqualTo() {
      AppointmentExample example = new AppointmentExample();
      Criteria criteria = example.andStatusGreaterThanOrEqualTo(5);
      
      assertNotNull(criteria);
      assertEquals("status >=", criteria.getValue());
      assertEquals("status", criteria.getField());
      assertEquals(5, criteria.getIntegerValue());
   }
}

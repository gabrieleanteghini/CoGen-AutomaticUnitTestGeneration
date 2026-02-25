package com.hisen.bean.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class andBookIdGreaterThanOrEqualToTest {

  @Test
  public void testAndBookIdGreaterThanOrEqualTo() {
    AppointmentExample.Criteria criteria = new AppointmentExample.Criteria();
    AppointmentExample.Criteria result = criteria.andBookIdGreaterThanOrEqualTo(5);

    // Assertions
    assertSame(criteria, result);
    assertEquals("book_id >=", criteria.getCriteria().get(0).getCondition());
    assertEquals(5, criteria.getCriteria().get(0).getValue());
    assertEquals("bookId", criteria.getCriteria().get(0).getProperty());
  }
}

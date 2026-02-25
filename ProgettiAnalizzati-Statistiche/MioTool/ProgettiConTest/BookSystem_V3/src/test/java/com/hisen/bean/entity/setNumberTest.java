package com.hisen.bean.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.Book;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class setNumberTest {

  private Book book;

  @Before
  public void setUp() {
    book = new Book();
  }

  @Test
  public void testSetNumber() {
    // Test case 1: positive number
    int number1 = 10;
    book.setNumber(number1);
    assertEquals(number1, book.getNumber());

    // Test case 2: zero
    int number2 = 0;
    book.setNumber(number2);
    assertEquals(number2, book.getNumber());

    // Test case 3: negative number
    int number3 = -5;
    book.setNumber(number3);
    assertEquals(number3, book.getNumber());
  }
}

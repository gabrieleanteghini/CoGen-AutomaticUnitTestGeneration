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

public class getNameTest {

  private Book book;

  @Before
  public void setup() {
    book = new Book();
  }

  @Test
  public void testGetName() {
    // Arrange
    String expectedName = "Harry Potter";
    book.setName(expectedName);

    // Act
    String actualName = book.getName();

    // Assert
    assertEquals(expectedName, actualName);
  }
}

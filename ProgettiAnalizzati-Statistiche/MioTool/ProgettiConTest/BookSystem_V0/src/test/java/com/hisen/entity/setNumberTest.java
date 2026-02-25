package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setNumberTest {

  private Book book;

  @Before
  public void setUp() {
    book = new Book();
  }

  @Test
  public void testSetNumber() {
    // Set
    int number = 10;

    // Act
    book.setNumber(number);

    // Assert
    assertEquals(number, book.getNumber());
  }

}

package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.aspectj.lang.annotation.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getBookIdTest {
  
  private Book book;
  
  @Test
  public void testGetBookId() {
    book = new Book();
    book.setBookId(123);
    book.setName("Java Programming");
    book.setNumber(5);
    book.setDetail("A comprehensive guide to Java programming.");
    assertEquals(123, book.getBookId());
  }
}

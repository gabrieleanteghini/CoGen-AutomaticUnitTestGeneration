package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getDetailTest {
  
  private Book book;

  @Before
  public void setUp() {
    book = new Book();
    book.setDetail("Sample Detail");
  }

  @Test
  public void testGetDetail() {
    String detail = book.getDetail();
    assertEquals("Sample Detail", detail);
  }
}

package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getNameTest {
  
  @Test
  public void testGetName() {
    Book book = new Book();
    book.setName("Java Programming");
    assertEquals("Java Programming", book.getName());
  }
  
}

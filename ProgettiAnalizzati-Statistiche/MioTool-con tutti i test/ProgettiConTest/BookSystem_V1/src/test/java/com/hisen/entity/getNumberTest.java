package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getNumberTest {
  
  @Test
  public void testGetNumber() {
    Book book = new Book();
    
    // Test case 1: number is 0
    book.setNumber(0);
    assertEquals(0, book.getNumber());
    
    // Test case 2: number is positive
    book.setNumber(5);
    assertEquals(5, book.getNumber());
    
    // Test case 3: number is negative
    book.setNumber(-3);
    assertEquals(-3, book.getNumber());
  }
  
}

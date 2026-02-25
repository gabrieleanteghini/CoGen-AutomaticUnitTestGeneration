package com.hisen.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class deleteBookByIdTest {
      
    // Test case 4: Deleting a book with null id
    @Test
    public void testDeleteBookById_NullId() {
      Long nullBookId = null;
      Object bookService;
      int result = bookService.deleteBookById(nullBookId);
      assertEquals(0, result);
    }
    
    // Test case 5: Deleting a book with zero id
    @Test
    public void testDeleteBookById_ZeroId() {
      long zeroBookId = 0;
      Object bookService;
      int result = bookService.deleteBookById(zeroBookId);
      assertEquals(0, result);
    }
    
    // Test case 6: Deleting a book with a very large id
    @Test
    public void testDeleteBookById_VeryLargeId() {
      long veryLargeBookId = Long.MAX_VALUE;
      Object bookService;
      int result = bookService.deleteBookById(veryLargeBookId);
      assertEquals(0, result);
    }
    
  }


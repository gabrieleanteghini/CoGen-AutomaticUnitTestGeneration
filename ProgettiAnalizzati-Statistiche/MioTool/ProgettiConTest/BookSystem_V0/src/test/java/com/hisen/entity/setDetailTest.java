package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setDetailTest {
  
  @Test
  public void testSetDetail() {
    // Arrange
    Book book = new Book();
    String detail = "Sample detail";
    
    // Act
    book.setDetail(detail);
    
    // Assert
    assertEquals(detail, book.getDetail());
  }
}

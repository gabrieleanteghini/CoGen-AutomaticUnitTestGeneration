package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteBookByIdTest {
  
  BookDao bookDao = new BookDaoImpl(); // Replace BookDaoImpl with the actual implementation class
  
  @Test
  void testDeleteBookById() {
    // Create a test Book object
    Book book = new Book();
    book.setId(1); // Replace 1 with the actual book id to be deleted
    
    // Call the deleteBookById method
    int result = bookDao.deleteBookById(book.getId());
    
    // Check if the deletion was successful
    assertEquals(1, result);
  }
  
}

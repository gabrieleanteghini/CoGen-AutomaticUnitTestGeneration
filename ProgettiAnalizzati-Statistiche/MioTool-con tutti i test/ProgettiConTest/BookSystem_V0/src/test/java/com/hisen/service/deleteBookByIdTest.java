package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import com.hisen.service.BookService;
import com.hisen.entity.Book;
import java.util.List;

public class deleteBookByIdTest {
  
  private BookService bookService;
  
  @BeforeEach
  public void setUp() {
    // Initialize the bookService object
    bookService = new BookServiceImpl();
  }
  
  @Test
  public void testDeleteBookById() {
    // Create a new book
    Book book = new Book();
    // Set the book details
    book.setId(1);
  
    // Add the book
    int addRowCount = bookService.addBook(book);
    assertEquals(1, addRowCount, "Expected 1 row to be added");
    
    // Delete the book by id
    int deleteRowCount = bookService.deleteBookById(book.getId());
    assertEquals(1, deleteRowCount, "Expected 1 row to be deleted");
    
    // Get the book by id
    Book deletedBook = bookService.getById(book.getId());
    assertNull(deletedBook, "Expected null book since it has been deleted");
  }
}

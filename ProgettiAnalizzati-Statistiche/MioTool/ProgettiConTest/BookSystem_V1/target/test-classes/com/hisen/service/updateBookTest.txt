package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*; 
 import org.junit.jupiter.api.*;

public class updateBookTest {
   private BookService bookService;

   @BeforeEach
   void setUp() {
     // Initialize bookService before each test
     bookService = new BookServiceImpl();
   }

   @Test
   void testUpdateBook() {
     // Test when book is updated successfully
     Book book = new Book();
     int result = bookService.updateBook(book);
     assertEquals(1, result);

     // Test when book is not updated successfully
     Book invalidBook = new Book();
     invalidBook.setId(-1);
     int invalidResult = bookService.updateBook(invalidBook);
     assertEquals(0, invalidResult);
   }
 }

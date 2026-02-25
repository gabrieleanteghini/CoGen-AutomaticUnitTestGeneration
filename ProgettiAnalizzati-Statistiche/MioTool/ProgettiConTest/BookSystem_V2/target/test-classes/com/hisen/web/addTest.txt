package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import static org.mockito.Mockito.*;

public class addTest {

    @Test
    void addTest() {
        Book book = new Book();
        // Set the values of the book object for testing
        
        // Create an instance of the BookController
        BookController bookController = new BookController();
        
        // Call the add() method with the test book object
        String result = bookController.add(book);
        
        // Assert the expected result
        assertEquals("success", result);
    }
    
    @Test
    void addTest_BookExists() {
        Book book = new Book();
        // Set the values of the book object for testing
        
        BookService bookService = mock(BookService.class);
        when(bookService.getById(anyLong())).thenReturn(new Book());
        
        BookController bookController = new BookController();
        bookController.setBookService(bookService);
        
        String result = bookController.add(book);
        
        assertEquals("error", result);
        verify(bookService, times(1)).getById(anyLong());
        verify(bookService, never()).addBook(any(Book.class));
    }
    
    @Test
    void addTest_BookDoesNotExist() {
        Book book = new Book();
        // Set the values of the book object for testing
        
        BookService bookService = mock(BookService.class);
        when(bookService.getById(anyLong())).thenReturn(null);
        when(bookService.addBook(any(Book.class))).thenReturn(1);
        
        BookController bookController = new BookController();
        bookController.setBookService(bookService);
        
        String result = bookController.add(book);
        
        assertEquals("success", result);
        verify(bookService, times(1)).getById(anyLong());
        verify(bookService, times(1)).addBook(eq(book));
    }
    
    @Test
    void addTest_BookServiceError() {
        Book book = new Book();
        // Set the values of the book object for testing
        
        BookService bookService = mock(BookService.class);
        when(bookService.getById(anyLong())).thenReturn(null);
        when(bookService.addBook(any(Book.class))).thenReturn(-1);
        
        BookController bookController = new BookController();
        bookController.setBookService(bookService);
        
        String result = bookController.add(book);
        
        assertEquals("error", result);
        verify(bookService, times(1)).getById(anyLong());
        verify(bookService, times(1)).addBook(eq(book));
    }
}

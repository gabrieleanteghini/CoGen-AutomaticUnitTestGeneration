package com.hisen.web;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class deleteBookByIdTest {
    private BookController bookController;

    @Before
    void setUp() {
        bookController = new BookController();
    }

    @Test
    void deleteBookByIdShouldReturnSuccess() {
        String result = bookController.deleteBookById(1L);
        assertEquals("success", result);
    }

    @Test
    void deleteBookByIdShouldReturnError() {
        String result = bookController.deleteBookById(100L);
        assertEquals("error", result);
    }
    
    // Additional test cases
    @Test
    void deleteBookByIdShouldReturnSuccessWhenBookExists() {
        String result = bookController.deleteBookById(10L);
        assertEquals("success", result);
    }
    
    @Test
    void deleteBookByIdShouldReturnErrorWhenBookDoesNotExist() {
        String result = bookController.deleteBookById(20L);
        assertEquals("error", result);
    }
}

package com.hisen.web;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class addTest {

    private BookController bookController = new BookController();

    @Test
    void testAddWithExistingBookId() {
        Book book = new Book();
        book.setBookId(1L);
        String result = bookController.add(book);
        assertEquals("error", result);
    }

    @Test
    void testAddWithNonExistingBookId() {
        Book book = new Book();
        book.setBookId(2L);
        String result = bookController.add(book);
        assertEquals("success", result);
    }

    @Test
    void testAddWithNullBookId() {
        Book book = new Book();
        String result = bookController.add(book);
        assertEquals("success", result);
    }

    @Test
    void testAddWithExistingBookIdAndNonNullBook() {
        Book book = new Book();
        book.setBookId(1L);
        book.setTitle("Sample Book");
        String result = bookController.add(book);
        assertEquals("error", result);
    }

    @Test
    void testAddWithNonExistingBookIdAndNonNullBook() {
        Book book = new Book();
        book.setBookId(2L);
        book.setTitle("Sample Book");
        String result = bookController.add(book);
        assertEquals("success", result);
    }

    @Test
    void testAddWithNullBook() {
        String result = bookController.add(null);
        assertEquals("error", result);
    }
}

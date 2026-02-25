package com.hisen.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;

public class updateBookTest {

    private BookService bookService;

    @Before
    public void setUp() {
        bookService = new BookServiceImpl();
    }

    @Test
    public void testUpdateBook() {
        // given
        Book existingBook = new Book();
        existingBook.setId(1);
        existingBook.setTitle("Existing Book Title");
        existingBook.setAuthor("Existing Book Author");

        // when
        int result = bookService.updateBook(existingBook);

        // then
        assertEquals(1, result);
    }

    @Test
    public void testUpdateBook_InvalidId() {
        // given
        Book book = new Book();
        book.setId(-1);
        book.setTitle("New Book Title");
        book.setAuthor("New Book Author");

        // when
        int result = bookService.updateBook(book);

        // then
        assertEquals(0, result);
    }

    @Test
    public void testUpdateBook_NullBook() {
        // given
        Book book = null;

        // when
        int result = bookService.updateBook(book);

        // then
        assertEquals(0, result);
    }

    @Test
    public void testUpdateBook_EmptyTitle() {
        // given
        Book book = new Book();
        book.setId(2);
        book.setTitle("");
        book.setAuthor("New Book Author");

        // when
        int result = bookService.updateBook(book);

        // then
        assertEquals(0, result);
    }

    // more test cases...

}

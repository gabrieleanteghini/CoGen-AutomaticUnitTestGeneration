package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class addTest {

    private BookService bookService;
    private BookController bookController;

    @BeforeEach
    public void setUp() {
        bookService = new BookService();
        bookController = new BookController();
        bookController.setBookService(bookService);
    }

    @Test
    public void testAddBookSuccess() {
        Book book = new Book();
        book.setBookId(1L);
        book.setTitle("Book Title");
        book.setAuthor("Book Author");

        String result = bookController.add(book);

        assertEquals("success", result);
    }

    @Test
    public void testAddBookFailure() {
        Book book = new Book();
        book.setBookId(1L);
        book.setTitle("Book Title");
        book.setAuthor("Book Author");

        bookService.addBook(book);

        String result = bookController.add(book);

        assertEquals("error", result);
    }

    @Test
    public void testAddBookWithExistingId() {
        Book book = new Book();
        book.setBookId(1L);
        book.setTitle("Book Title");
        book.setAuthor("Book Author");

        String result = bookController.add(book);

        assertEquals("error", result);
    }

    @Test
    public void testAddBookWithoutExistingId() {
        Book book = new Book();
        book.setBookId(2L);
        book.setTitle("Book Title");
        book.setAuthor("Book Author");

        String result = bookController.add(book);

        assertEquals("success", result);
    }

    @Test
    public void testAddBookWithNullObject() {
        Book book = null;

        String result = bookController.add(book);

        assertEquals("error", result);
    }
}

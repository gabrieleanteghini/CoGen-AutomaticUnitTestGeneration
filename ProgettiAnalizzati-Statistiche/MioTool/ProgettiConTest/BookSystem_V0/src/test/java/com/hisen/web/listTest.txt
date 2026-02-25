package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class listTest {

    private BookController bookController;

    @BeforeEach
    void setUp() {
        bookController = new BookController();
    }

    @Test
    void testList() {
        Model model = new Model();
        String result = bookController.list(model);

        assertEquals("list", result);
        assertNotNull(model.getAttribute("list"));
    }

    @Test
    void testEmptyList() {
        Model model = new Model();
        String result = bookController.list(model);

        assertEquals("list", result);
        assertNotNull(model.getAttribute("list"));
        List<Book> list = (List<Book>) model.getAttribute("list");
        assertTrue(list.isEmpty());
    }

    @Test
    void testListWithBooks() {
        // Add some books to the database
        Book book1 = new Book("Title 1", "Author 1");
        bookService.addBook(book1);
        Book book2 = new Book("Title 2", "Author 2");
        bookService.addBook(book2);

        Model model = new Model();
        String result = bookController.list(model);

        assertEquals("list", result);
        assertNotNull(model.getAttribute("list"));
        List<Book> list = (List<Book>) model.getAttribute("list");
        assertFalse(list.isEmpty());
        assertEquals(2, list.size());
        assertTrue(list.contains(book1));
        assertTrue(list.contains(book2));
    }
}

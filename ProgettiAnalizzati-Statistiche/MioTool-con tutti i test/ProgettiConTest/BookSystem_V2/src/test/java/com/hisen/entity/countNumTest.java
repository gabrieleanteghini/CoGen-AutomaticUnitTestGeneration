package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class countNumTest {
    private BookDao bookDao;

    // setup method
    @Before
    void setup() {
        // create an instance of BookDao (either by mocking or initializing with actual implementation)
        bookDao = new BookDaoImpl();
    }

    @Test
    void testCountNum() {
        int count = bookDao.countNum();
        assertEquals(10, count);
    }

    @Test
    void testCountNumNoBooks() {
        bookDao.deleteAllBooks();
        int count = bookDao.countNum();
        assertEquals(0, count);
    }

    @Test
    void testCountNumOneBook() {
        Book book = new Book("Test Book", "Test Author");
        bookDao.addBook(book);
        int count = bookDao.countNum();
        assertEquals(1, count);
    }

    @Test
    void testCountNumMultipleBooks() {
        Book book1 = new Book("Book 1", "Author 1");
        Book book2 = new Book("Book 2", "Author 2");
        Book book3 = new Book("Book 3", "Author 3");

        bookDao.addBook(book1);
        bookDao.addBook(book2);
        bookDao.addBook(book3);

        int count = bookDao.countNum();
        assertEquals(3, count);
    }
}

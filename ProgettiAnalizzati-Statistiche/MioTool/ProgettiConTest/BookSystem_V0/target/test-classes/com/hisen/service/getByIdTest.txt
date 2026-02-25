package com.hisen.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;
import com.hisen.service.impl.BookServiceImpl;

public class getByIdTest {

    private BookService bookService;

    @Before
    public static void setUpClass() {
        // Set up once before running all tests
    }

    @Before
    public void setUp() {
        // Set up before running each test
        bookService = new BookServiceImpl();
    }

    @Test
    public void testGetById_existingBookId_returnsBook() {
        // Arrange
        long bookId = 1;

        // Act
        Book book = bookService.getById(bookId);

        // Assert
        assertNotNull(book);
        assertEquals(bookId, book.getBookId());
    }

    @Test
    public void testGetById_nonExistingBookId_returnsNull() {
        // Arrange
        long bookId = -1;

        // Act
        Book book = bookService.getById(bookId);

        // Assert
        assertNull(book);
    }

    @Test
    public void testGetById_zeroBookId_returnsNull() {
        // Arrange
        long bookId = 0;

        // Act
        Book book = bookService.getById(bookId);

        // Assert
        assertNull(book);
    }

    @Test
    public void testGetById_multipleExistingBookIds_returnsBooks() {
        // Arrange
        long bookId1 = 1;
        long bookId2 = 2;
        long bookId3 = 3;

        // Act
        Book book1 = bookService.getById(bookId1);
        Book book2 = bookService.getById(bookId2);
        Book book3 = bookService.getById(bookId3);

        // Assert
        assertNotNull(book1);
        assertEquals(bookId1, book1.getBookId());
        assertNotNull(book2);
        assertEquals(bookId2, book2.getBookId());
        assertNotNull(book3);
        assertEquals(bookId3, book3.getBookId());
    }

    @AfterEach
    public void tearDown() {
        // Clean up after running each test
    }

    @AfterEach
    public static void tearDownClass() {
        // Clean up once after running all tests
    }
}

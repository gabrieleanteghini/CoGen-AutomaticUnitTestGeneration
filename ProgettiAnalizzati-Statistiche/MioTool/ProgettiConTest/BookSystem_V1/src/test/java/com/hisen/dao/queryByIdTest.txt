package com.hisen.dao;

import com.hisen.dao.BookDao;
import com.hisen.entity.Book;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class queryByIdTest {

    private BookDao bookDao;

    @BeforeEach
    void setUp() {
        // Initialize bookDao for each test method
        bookDao = new BookDaoImpl();
    }

    @Test
    void testQueryById() {
        long id = 1;
        Book book = bookDao.queryById(id);

        // Assertions
        assertEquals(id, book.getId());
        assertNotNull(book.getTitle());
        assertNotNull(book.getAuthor());
        assertNotNull(book.getPrice());
    }

    @Test
    void testQueryByIdWithInvalidId() {
        long id = -1; // Invalid book id
        Book book = bookDao.queryById(id);

        // Assertions
        assertNull(book); // Expecting null result for invalid id
    }

    @Test
    void testQueryByIdWithNonexistentId() {
        long id = 123456; // Nonexistent book id
        Book book = bookDao.queryById(id);

        // Assertions
        assertNull(book); // Expecting null result for nonexistent id
    }
}

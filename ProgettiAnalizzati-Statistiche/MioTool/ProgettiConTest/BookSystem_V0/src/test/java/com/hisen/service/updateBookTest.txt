package com.hisen.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class updateBookTest {

    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookService = new BookServiceImpl();
    }

    @Test
    void testUpdateBook() {
        // Test case 1: Updating an existing book
        Book book1 = new Book();
        book1.setId(1);
        book1.setTitle("Java Programming");
        book1.setAuthor("John Doe");
        book1.setPrice(29.99);

        int result1 = bookService.updateBook(book1);
        assertEquals(1, result1, "Updating an existing book should return 1");

        // Test case 2: Updating a non-existing book
        Book book2 = new Book();
        book2.setId(10);
        book2.setTitle("Python Programming");
        book2.setAuthor("Jane Doe");
        book2.setPrice(39.99);

        int result2 = bookService.updateBook(book2);
        assertEquals(0, result2, "Updating a non-existing book should return 0");
        
        // Test case 3: Updating a book with null title
        Book book3 = new Book();
        book3.setId(3);
        book3.setTitle(null);
        book3.setAuthor("Smith");
        book3.setPrice(19.99);

        int result3 = bookService.updateBook(book3);
        assertEquals(0, result3, "Updating a book with null title should return 0");

        // Test case 4: Updating a book with empty title
        Book book4 = new Book();
        book4.setId(4);
        book4.setTitle("");
        book4.setAuthor("William");
        book4.setPrice(9.99);

        int result4 = bookService.updateBook(book4);
        assertEquals(0, result4, "Updating a book with empty title should return 0");
    }
}

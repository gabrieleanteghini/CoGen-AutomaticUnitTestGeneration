package com.hisen.entity;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class toStringTest {
    private Book book;

    @Before
    public void setUp() {
        book = new Book();
    }

    @Test
    public void testToString() {
        book.setBookId(1);
        book.setName("Java Programming");
        book.setNumber(10);
        book.setDetail("Introduction to Java programming");

        String expectedString = "Book{bookId=1, name='Java Programming', number=10, detail='Introduction to Java programming'}";
        String actualString = book.toString();

        assertEquals(expectedString, actualString);
    }
}

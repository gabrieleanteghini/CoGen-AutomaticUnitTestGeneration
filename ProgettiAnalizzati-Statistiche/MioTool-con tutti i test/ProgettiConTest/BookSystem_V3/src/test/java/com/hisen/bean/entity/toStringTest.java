package com.hisen.bean.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.bean.entity.Book;
import com.hisen.bean.entity.AppointmentExample.Criteria;

public class toStringTest {

    private Book book;

    @Before
    public void setUp() {
        book = new Book();
    }

    @Test
    public void testToString() {
        book.setBookId(1L);
        book.setName("Book Name");
        book.setNumber(10);
        book.setDetail("Book Detail");

        String expected = "Book{bookId=1, name='Book Name', number=10, detail='Book Detail'}";
        String actual = book.toString();

        assertEquals(expected, actual);
    }
}

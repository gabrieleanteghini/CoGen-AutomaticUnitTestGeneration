package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getDetailTest {

    private Book book;

    @Before
    public void setUp() {
        book = new Book();
    }

    @Test
    public void testGetDetail() {
        // Test case 1
        String detail = "Sample detail";
        book.setDetail(detail);
        assertEquals(detail, book.getDetail());

        // Test case 2
        String detail2 = "";
        book.setDetail(detail2);
        assertEquals(detail2, book.getDetail());

        // Test case 3
        String detail3 = null;
        book.setDetail(detail3);
        assertNull(book.getDetail());
    }

}

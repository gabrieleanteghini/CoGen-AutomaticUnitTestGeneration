package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getDetailTest {
    
    @Test
    public void testGetDetail() {
        Book book = new Book();
        book.setDetail("Test Detail");
        String detail = book.getDetail();
        assertEquals("Test Detail", detail);
    }
}

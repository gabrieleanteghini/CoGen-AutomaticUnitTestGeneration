package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setNameTest {

    // Test for setName method
    @Test
    public void testSetName() {
        // Create a new Book object
        Book book = new Book();

        // Set the name using the setName method
        book.setName("Java Programming");

        // Verify that the name has been set correctly
        assertEquals("Java Programming", book.getName());
    }

}

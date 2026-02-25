package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class getNameTest {

  @Test
  public void testGetName() {
    // Create a new instance of Book
    Book book = new Book();

    // Set the name of the Book
    String expectedName = "Harry Potter";
    book.setName(expectedName);

    // Get the name from the Book
    String actualName = book.getName();

    // Assert that the expected name matches the actual name
    assertEquals(expectedName, actualName);
  }

}

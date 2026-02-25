package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setNumberTest {
  
  @Test
  public void testSetNumber() {
    Book book = new Book();
    book.setNumber(5);
    assertEquals(5, book.getNumber());
  }
}

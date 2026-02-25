package com.hisen.service.impl;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class countNumTest {

  private BookServiceImpl bookServiceImpl;

  @Before
  public void setup() {
    bookServiceImpl = new BookServiceImpl();
  }

  @Test
  public void testCountNum() {
    int result = bookServiceImpl.countNum();
    assertEquals(0, result);
  }

  @Test
  public void testCountNum_OneBook() {
    long bookId1 = 1;
    Book book1 = new Book();
    book1.setBookId(bookId1);

    bookServiceImpl.addBook(book1);

    int result = bookServiceImpl.countNum();
    assertEquals(1, result);
  }

  @Test
  public void testCountNum_MultipleBooks() {
    long bookId1 = 1;
    long bookId2 = 2;
    long bookId3 = 3;
    Book book1 = new Book();
    book1.setBookId(bookId1);
    Book book2 = new Book();
    book2.setBookId(bookId2);
    Book book3 = new Book();
    book3.setBookId(bookId3);

    bookServiceImpl.addBook(book1);
    bookServiceImpl.addBook(book2);
    bookServiceImpl.addBook(book3);

    int result = bookServiceImpl.countNum();
    assertEquals(3, result);
  }
}

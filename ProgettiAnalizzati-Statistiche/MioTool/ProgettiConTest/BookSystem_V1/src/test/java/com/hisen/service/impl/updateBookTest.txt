package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import com.hisen.entity.Book;

public class updateBookTest {

  private BookServiceImpl bookService;

  @BeforeEach
  void setUp() {
    bookService = new BookServiceImpl();
  }

  @Test
  void updateBook_Should_Return_Updated_Book_Count() {
    Book book = new Book();
    int expected = 1;
    int actual = bookService.updateBook(book);
    assertEquals(expected, actual);
  }

  @Test
  void updateBook_Should_Return_Zero_When_Book_Not_Found() {
    Book book = new Book();
    book.setId(100);
    int expected = 0;
    int actual = bookService.updateBook(book);
    assertEquals(expected, actual);
  }

  @Test
  void updateBook_Should_Return_Zero_When_Book_Title_Is_Null() {
    Book book = new Book();
    book.setTitle(null);
    int expected = 0;
    int actual = bookService.updateBook(book);
    assertEquals(expected, actual);
  }

  @Test
  void updateBook_Should_Return_Zero_When_Book_Author_Is_Null() {
    Book book = new Book();
    book.setAuthor(null);
    int expected = 0;
    int actual = bookService.updateBook(book);
    assertEquals(expected, actual);
  }

  @Test
  void updateBook_Should_Return_Zero_When_Book_Title_Is_Empty() {
    Book book = new Book();
    book.setTitle("");
    int expected = 0;
    int actual = bookService.updateBook(book);
    assertEquals(expected, actual);
  }

  @Test
  void updateBook_Should_Return_Zero_When_Book_Author_Is_Empty() {
    Book book = new Book();
    book.setAuthor("");
    int expected = 0;
    int actual = bookService.updateBook(book);
    assertEquals(expected, actual);
  }
}

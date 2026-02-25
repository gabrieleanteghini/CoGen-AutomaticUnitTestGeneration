package com.hisen.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.hisen.dao.BookDao;
import com.hisen.entity.Book;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Before;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class countNumTest {

  @InjectMocks
  private BookServiceImpl bookService;

  @Mock
  private BookDao bookDao;

  @Before
  void setUp() {
    MockitoAnnotations.initMocks(this);
  }

  @Test
  void testCountNum() {
    int expectedResult = 10;
    when(bookDao.countNum()).thenReturn(expectedResult);

    int actualResult = bookService.countNum();

    assertEquals(expectedResult, actualResult);
  }
}

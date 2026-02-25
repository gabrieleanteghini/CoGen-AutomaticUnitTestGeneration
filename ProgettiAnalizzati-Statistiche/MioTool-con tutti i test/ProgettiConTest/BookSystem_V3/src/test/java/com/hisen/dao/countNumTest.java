package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class countNumTest {
  
  private BookDao bookDao;
  
  @Before
  void setUp() {
    bookDao = new BookDaoImpl(); // Replace with actual implementation class
  }
  
  @Test
  void testCountNum() {
    int count = bookDao.countNum();
    assertEquals(0, count); // Replace with actual expected count
  }
}

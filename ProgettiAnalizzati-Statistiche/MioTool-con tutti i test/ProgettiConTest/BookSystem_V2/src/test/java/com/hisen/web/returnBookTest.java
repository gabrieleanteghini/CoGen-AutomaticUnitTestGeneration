package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class returnBookTest {

  private AppointmengtController controller;

  @Before
  void setUp() {
    controller = new AppointmengtController();
  }

  @Test
  void testReturnBook() {
    // Arrange
    int bookId = 1;
    int userNumber = 12345;

    // Act
    String result = controller.returnBook(bookId, userNumber);

    // Assert
    assertEquals("\"还书失败\"", result);
  }
}

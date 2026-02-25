package com.hisen.web;

// Existing JUnit tests
package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class countNumTest {

    private BookController bookController;

    @Before
    public void init() {
        bookController = new BookController();
    }

    @Test
    public void testCountNum() {
        int result = bookController.countNum();
        assertEquals(0, result); // Replace 0 with the expected result
    }
}

// New JUnit tests
@Test
public void testCountNumWithZeroBooks() {
    when(bookService.countNum()).thenReturn(0);
    int result = bookController.countNum();
    assertEquals(0, result);
}

@Test
public void testCountNumWithTenBooks() {
    when(bookService.countNum()).thenReturn(10);
    int result = bookController.countNum();
    assertEquals(1, result);
}

@Test
public void testCountNumWithElevenBooks() {
    when(bookService.countNum()).thenReturn(11);
    int result = bookController.countNum();
    assertEquals(2, result);
}

@Test
public void testCountNumWithNegativeBooks() {
    when(bookService.countNum()).thenReturn(-10);
    int result = bookController.countNum();
    assertEquals(0, result);
}

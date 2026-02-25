package com.hisen.controller;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class returnBookTest {

    private AppointmengtController controller;

    @Before
    public void setUp() {
        controller = new AppointmengtController();
    }

    @Test
    public void testReturnBook() {
        int bookId = 1;
        int userNumber = 12345;
        String expected = "\"还书失败\"";
        String result = controller.returnBook(bookId, userNumber);
        assertEquals(expected, result);
    }
}

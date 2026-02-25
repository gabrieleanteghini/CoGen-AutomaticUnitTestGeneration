package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class appointTest {

    private AppointmengtController appointmengtController;

    @Before
    public void setup() {
        appointmengtController = new AppointmengtController();
    }

    @Test
    public void testAppoint() {
        int bookId = 103;
        int userNumber = 20080808;
        String holdDay = "20";
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        assertEquals("借书成功", result);
    }
    
    @Test
    public void testInvalidBookId() {
        int bookId = -1;
        int userNumber = 20080808;
        String holdDay = "20";
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        assertEquals("借书失败", result);
    }
    
    @Test
    public void testInvalidUserNumber() {
        int bookId = 103;
        int userNumber = -1;
        String holdDay = "20";
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        assertEquals("借书失败", result);
    }
    
    @Test
    public void testInvalidHoldDay() {
        int bookId = 103;
        int userNumber = 20080808;
        String holdDay = "";
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        assertEquals("借书失败", result);
    }
    
    @Test
    public void testDuplicateAppointment() {
        int bookId = 103;
        int userNumber = 20080808;
        String holdDay = "20";
        // Make a duplicate appointment first
        appointmengtController.appoint(bookId, userNumber, holdDay);
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        assertEquals("借书失败", result);
    }
    
    @Test
    public void testInvalidParameters() {
        int bookId = 0;
        int userNumber = 0;
        String holdDay = "0";
        String result = appointmengtController.appoint(bookId, userNumber, holdDay);
        assertEquals("借书失败", result);
    }
}

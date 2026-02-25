package com.spotify.simple;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.sql.Date;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class mainTest {

    @Test
    public void main_OutputHelloWorld_AssertEquals() {
        String expected = "Hello, world!";
        Main.main(new String[] {});
        assertEquals(expected, systemOutContent().toString().trim());
    }

    // Helper method to capture console output
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOutput;

    @Before
    public void setup() {
        outputStream = new ByteArrayOutputStream();
        originalOutput = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void restore() {
        System.setOut(originalOutput);
    }

    private String systemOutContent() {
        return outputStream.toString();
    }
}
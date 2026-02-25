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
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class mainTest {

    @Test
    public void testMain() {
        // your code
    }

    @Test
    public void testMain_PrintsHelloWorld() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(outputStream));

        Main.main(new String[]{});

        String printedOutput = outputStream.toString().trim();
        assertEquals("Hello, world!", printedOutput);

        System.setOut(oldOut);
    }

    @Test
    public void testMain_ContainsCorrectArguments() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(outputStream));

        Main.main(new String[]{"arg1", "arg2"});

        String printedOutput = outputStream.toString().trim();
        assertTrue(printedOutput.contains("arg1"));
        assertTrue(printedOutput.contains("arg2"));

        System.setOut(oldOut);
    }

    @Test
    public void testMain_DoesNotContainIncorrectArguments() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream oldOut = System.out;
        System.setOut(new PrintStream(outputStream));

        Main.main(new String[]{"arg1", "arg2"});

        String printedOutput = outputStream.toString().trim();
        assertFalse(printedOutput.contains("arg3"));

        System.setOut(oldOut);
    }
}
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
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testMainOutput() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        Main.main(new String[0]);
        String output = outputStream.toString().trim();
        System.setOut(originalOut);
        assertEquals("Hello, world!", output);
    }

    @Test
    public void testMainWithArgs() {
        String[] args = {"arg1", "arg2"};
        assertDoesNotThrow(() -> Main.main(args));
    }
}
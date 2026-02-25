package com.spotify.simple;

// Import necessary classes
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
    public void testMain() {
        // Create dummy args for testing
        String[] args = new String[0];

        // Call the method under test
        Main.main(args);

        // Assert that the correct output is printed
        assertEquals("Hello, world!\n", outContent.toString());
    }
}
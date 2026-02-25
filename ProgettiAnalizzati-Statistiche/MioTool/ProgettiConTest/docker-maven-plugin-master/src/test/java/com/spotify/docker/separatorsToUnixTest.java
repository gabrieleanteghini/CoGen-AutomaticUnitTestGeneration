package com.spotify.docker;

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

import com.spotify.docker.BuildMojo;

public class separatorsToUnixTest {

    @Test
    public void testSeparatorsToUnix_forNullPath_returnsNull() {
        assertNull(BuildMojo.separatorsToUnix(null));
    }

    @Test
    public void testSeparatorsToUnix_forPathWithoutWindowsSeparator_returnsSamePath() {
        assertEquals("path/to/file", BuildMojo.separatorsToUnix("path/to/file"));
    }

    @Test
    public void testSeparatorsToUnix_forPathWithWindowsSeparator_returnsPathWithUnixSeparator() {
        assertEquals("path/to/file/in/unix", BuildMojo.separatorsToUnix("path\\to\\file\\in\\unix"));
    }

    @Test
    public void testSeparatorsToUnix_forEmptyPath_returnsEmptyPath() {
        assertEquals("", BuildMojo.separatorsToUnix(""));
    }

    @Test
    public void testSeparatorsToUnix_forPathWithMixedSeparators_returnsPathWithUnixSeparator() {
        assertEquals("path/to/file/in/unix", BuildMojo.separatorsToUnix("path/to\\file/in\\unix"));
    }


}

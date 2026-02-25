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

public class getForceTagsTest {

    @Test
    public void testGetForceTags() {
        BuildMojo buildMojo = new BuildMojo();
        boolean forceTags = buildMojo.getForceTags();
        assertEquals(false, forceTags);
    }

}

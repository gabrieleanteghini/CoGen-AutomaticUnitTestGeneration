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

public class getPushImageTest {
    
    @Test
    public void testGetPushImage() {
        BuildMojo buildMojo = new BuildMojo();
        boolean pushImage = buildMojo.getPushImage();
        assertFalse(pushImage);
    }
}

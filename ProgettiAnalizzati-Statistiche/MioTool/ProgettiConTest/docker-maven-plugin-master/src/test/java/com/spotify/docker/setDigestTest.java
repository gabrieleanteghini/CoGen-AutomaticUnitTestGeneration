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

import com.spotify.docker.DockerBuildInformation;

public class setDigestTest {
    
    @Test
    public void testSetDigest() {
        // Arrange
        String digest = "123456";
        DockerBuildInformation dockerBuildInfo = new DockerBuildInformation("image", null);
        
        // Act
        DockerBuildInformation result = dockerBuildInfo.setDigest(digest);
        
        // Assert
        assertEquals(digest, result.getDigest());
    }
}

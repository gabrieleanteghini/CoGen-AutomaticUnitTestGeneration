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

public class getImageTest {

    @Test
    public void testGetImage() {
        // Arrange
        String image = "test-image";
        DockerBuildInformation buildInfo = new DockerBuildInformation(image, null);

        // Act
        String result = buildInfo.getImage();

        // Assert
        assertEquals(image, result);
    }
}

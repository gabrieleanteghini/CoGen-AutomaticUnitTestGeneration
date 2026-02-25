package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import com.github.romankh3.image.comparison.exception.ImageComparisonException;
import com.github.romankh3.image.comparison.exception.ImageNotFoundException;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.awt.image.WritableRaster;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

public final class ImageComparisonUtilTest {

    @Test
    public void testReadImageFromResources_existingFile() {
        String path = "path/to/existing/image.jpg";
        BufferedImage image = null;
        try {
            image = ImageComparisonUtil.readImageFromResources(path);
        } catch (ImageComparisonException e) {
            fail("Error reading existing image from resources: " + e.getMessage());
        }
        assertNotNull(image);
    }

    @Test
    public void testReadImageFromResources_nonExistingFile() {
        String path = "path/to/nonExisting/image.jpg";
        assertThrows(ImageNotFoundException.class, () -> {
            ImageComparisonUtil.readImageFromResources(path);
        });
    }

    @Test
    public void testReadImageFromResources_invalidPath() {
        String path = "invalid/path/image.jpg";
        assertThrows(ImageComparisonException.class, () -> {
            ImageComparisonUtil.readImageFromResources(path);
        });
    }

    @Test
    public void testReadImageFromResources_existingFileInResources() {
        String path = "existing/image.jpg";
        BufferedImage image = null;
        try {
            image = ImageComparisonUtil.readImageFromResources(path);
        } catch (ImageComparisonException e) {
            fail("Error reading existing image from resources: " + e.getMessage());
        }
        assertNotNull(image);
    }

    @Test
    public void testReadImageFromResources_fileWithInvalidExtension() {
        String path = "path/to/existing/image.png";
        assertThrows(ImageComparisonException.class, () -> {
            ImageComparisonUtil.readImageFromResources(path);
        });
    }

    @Test
    public void testReadImageFromResources_nullPath() {
        String path = null;
        assertThrows(IllegalArgumentException.class, () -> {
            ImageComparisonUtil.readImageFromResources(path);
        });
    }
}
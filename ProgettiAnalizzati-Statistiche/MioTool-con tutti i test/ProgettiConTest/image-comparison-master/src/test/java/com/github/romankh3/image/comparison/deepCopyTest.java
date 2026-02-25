package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.awt.image.BufferedImage;

public class deepCopyTest {

    @Test
    public void testDeepCopy() {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        
        BufferedImage copy = ImageComparisonUtil.deepCopy(img);
        
        assertNotNull(copy);
        assertNotSame(img, copy);
        assertEquals(img.getWidth(), copy.getWidth());
        assertEquals(img.getHeight(), copy.getHeight());
        assertEquals(img.getType(), copy.getType());
    }
    
    @Test
    public void testDeepCopyWithNullImage() {
        BufferedImage img = null;
        
        assertThrows(IllegalArgumentException.class, () -> {
            BufferedImage copy = ImageComparisonUtil.deepCopy(img);
        });
    }
    
    @Test
    public void testDeepCopyWithModifiedCopy() {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        img.setRGB(0, 0, 123456);
        
        BufferedImage copy = ImageComparisonUtil.deepCopy(img);
        
        assertEquals(img.getRGB(0, 0), copy.getRGB(0, 0));
        
        copy.setRGB(0, 0, 654321);
        
        assertNotEquals(img.getRGB(0, 0), copy.getRGB(0, 0));
    }
    
    @Test
    public void testDeepCopyWithDifferentImageType() {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_BYTE_GRAY);
        
        BufferedImage copy = ImageComparisonUtil.deepCopy(img);
        
        assertNotNull(copy);
        assertNotSame(img, copy);
        assertEquals(img.getWidth(), copy.getWidth());
        assertEquals(img.getHeight(), copy.getHeight());
        assertEquals(img.getType(), copy.getType());
    }
    
    @Test
    public void testDeepCopyWithAlphaPremultiplied() {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB_PRE);
        
        BufferedImage copy = ImageComparisonUtil.deepCopy(img);
        
        assertNotNull(copy);
        assertNotSame(img, copy);
        assertEquals(img.getWidth(), copy.getWidth());
        assertEquals(img.getHeight(), copy.getHeight());
        assertEquals(img.getType(), copy.getType());
        assertEquals(img.isAlphaPremultiplied(), copy.isAlphaPremultiplied());
    }
    
    @Test
    public void testDeepCopyWithAlphaNotPremultiplied() {
        BufferedImage img = new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB);
        
        BufferedImage copy = ImageComparisonUtil.deepCopy(img);
        
        assertNotNull(copy);
        assertNotSame(img, copy);
        assertEquals(img.getWidth(), copy.getWidth());
        assertEquals(img.getHeight(), copy.getHeight());
        assertEquals(img.getType(), copy.getType());
        assertEquals(img.isAlphaPremultiplied(), copy.isAlphaPremultiplied());
    }
    
}

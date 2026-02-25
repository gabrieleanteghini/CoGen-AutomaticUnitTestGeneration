package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setThresholdTest {
  
  @Test
  public void testSetThreshold() {
    // Create an instance of ImageComparison
    ImageComparison imageComparison = new ImageComparison(null, null, null);
    
    // Set the threshold value using setThreshold() method
    ImageComparison result = imageComparison.setThreshold(10);
    
    // Verify that the threshold value is set correctly
    assertEquals(10, result.getThreshold());
  }
}

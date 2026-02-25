package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class saveImageForDestinationTest {

    private ImageComparison imageComparison;

    @BeforeEach
    void setup() {
        imageComparison = new ImageComparison();
    }

    @Test
    void saveImageForDestination_shouldSaveImage_whenDestinationIsNotNull() {
        BufferedImage image = // set up BufferedImage object;
        Destination destination = // set up Destination object;
        imageComparison.setDestination(destination);
        imageComparison.saveImageForDestination(image);
        // add assertions to check if the image is saved correctly
    }

    @Test
    void saveImageForDestination_shouldNotSaveImage_whenDestinationIsNull() {
        BufferedImage image = // set up BufferedImage object;
        imageComparison.setDestination(null);
        imageComparison.saveImageForDestination(image);
        // add assertions to check if the image is not saved
    }

    @Test
    void saveImageForDestination_shouldNotSaveImage_whenImageIsNull() {
        BufferedImage image = null;
        Destination destination = // set up Destination object;
        imageComparison.setDestination(destination);
        imageComparison.saveImageForDestination(image);
        // add assertions to check if the image is not saved
    }

    @Test
    void saveImageForDestination_shouldNotSaveImage_whenDestinationAndImageAreNull() {
        BufferedImage image = null;
        imageComparison.setDestination(null);
        imageComparison.saveImageForDestination(image);
        // add assertions to check if the image is not saved
    }

    @Test
    void saveImageForDestination_shouldNotSaveImage_whenDestinationAndImageAreNotNull() {
        BufferedImage image = // set up BufferedImage object;
        Destination destination = // set up Destination object;
        imageComparison.setDestination(destination);
        imageComparison.saveImageForDestination(image);
        // add assertions to check if the image is saved correctly
    }
}

package com.github.romankh3.image.comparison;

@Test
void testSaveImage() {
    // Create a new temporary directory for testing
    File testDir;
    try {
        testDir = Files.createTempDirectory("imageComparisonTestDir").toFile();
    } catch (IOException e) {
        fail("Failed to create temporary directory");
        return;
    }

    // Create a test BufferedImage
    BufferedImage testImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);

    // Create a new test file that does not exist
    File testFile = new File(testDir, "test.png");

    // Call the saveImage method with the test file and image
    try {
        ImageComparisonUtil.saveImage(testFile, testImage);
    } catch (ImageComparisonException e) {
        fail("Failed to save image: " + e.getMessage());
    }

    // Assert that the file was created
    assertTrue(testFile.exists());

    // Assert that the saved image can be read back
    BufferedImage savedImage = null;
    try {
        savedImage = ImageIO.read(testFile);
    } catch (IOException e) {
        fail("Failed to read saved image: " + e.getMessage());
    }

    // Assert that the saved image is the same as the original test image
    assertNotNull(savedImage);
    assertEquals(testImage.getWidth(), savedImage.getWidth());
    assertEquals(testImage.getHeight(), savedImage.getHeight());
    for (int y = 0; y < testImage.getHeight(); y++) {
        for (int x = 0; x < testImage.getWidth(); x++) {
            assertEquals(testImage.getRGB(x, y), savedImage.getRGB(x, y));
        }
    }

    // Clean up the temporary directory after testing
    assertTrue(FileUtils.deleteQuietly(testDir));

    // Create a new temporary file for testing
    try {
        testFile = File.createTempFile("image", ".png");
    } catch (IOException e) {
        fail("Failed to create temporary file");
        return;
    }

    // Create a test BufferedImage
    testImage = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);

    // Call the saveImage method with the test file and image
    try {
        ImageComparisonUtil.saveImage(testFile, testImage);
    } catch (ImageComparisonException e) {
        fail("Failed to save image: " + e.getMessage());
    }

    // Assert that the file was created
    assertTrue(testFile.exists());

    // Assert that the saved image can be read back
    savedImage = null;
    try {
        savedImage = ImageIO.read(testFile);
    } catch (IOException e) {
        fail("Failed to read saved image: " + e.getMessage());
    }

    // Assert that the saved image is the same as the original test image
    assertNotNull(savedImage);
    assertEquals(testImage.getWidth(), savedImage.getWidth());
    assertEquals(testImage.getHeight(), savedImage.getHeight());
    for (int y = 0; y < testImage.getHeight(); y++) {
        for (int x = 0; x < testImage.getWidth(); x++) {
            assertEquals(testImage.getRGB(x, y), savedImage.getRGB(x, y));
        }
    }

    // Delete the temporary file after testing
    assertTrue(testFile.delete());
}
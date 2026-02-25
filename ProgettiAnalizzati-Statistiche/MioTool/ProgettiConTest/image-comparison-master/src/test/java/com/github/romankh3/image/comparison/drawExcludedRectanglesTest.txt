package com.github.romankh3.image.comparison;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class drawExcludedRectanglesTest {

  private ImageComparison imageComparison;

  @BeforeEach
  public void setup() {
    imageComparison = new ImageComparison(null, null);
  }

  @Test
  public void testDrawExcludedRectangles_withEnabledDraw_shouldDrawRectangles() {
    // Arrange
    Graphics2D graphics = createGraphics();
    // Set drawExcludedRectangles to true
    imageComparison.setDrawExcludedRectangles(true);

    // Act
    imageComparison.drawExcludedRectangles(graphics);

    // Assert
    assertTrue(graphics.getCalledDrawMethodCount() > 0, "Rectangles should be drawn");
  }

  @Test
  public void testDrawExcludedRectangles_withDisabledDraw_shouldNotDrawRectangles() {
    // Arrange
    Graphics2D graphics = createGraphics();
    // Set drawExcludedRectangles to false
    imageComparison.setDrawExcludedRectangles(false);

    // Act
    imageComparison.drawExcludedRectangles(graphics);

    // Assert
    assertEquals(0, graphics.getCalledDrawMethodCount(), "Rectangles should not be drawn");
  }

  @Test
  public void testDrawExcludedRectangles_withEnabledDrawAndFill_shouldDrawAndFillRectangles() {
    // Arrange
    Graphics2D graphics = createGraphics();
    // Set drawExcludedRectangles and fillExcludedRectangles to true
    imageComparison.setDrawExcludedRectangles(true);
    imageComparison.setFillExcludedRectangles(true);

    // Act
    imageComparison.drawExcludedRectangles(graphics);

    // Assert
    assertTrue(graphics.getCalledDrawMethodCount() > 0, "Rectangles should be drawn");
    assertTrue(graphics.getCalledFillMethodCount() > 0, "Rectangles should be filled");
  }

  @Test
  public void testDrawExcludedRectangles_withDisabledDrawAndFill_shouldNotDrawOrFillRectangles() {
    // Arrange
    Graphics2D graphics = createGraphics();
    // Set drawExcludedRectangles and fillExcludedRectangles to false
    imageComparison.setDrawExcludedRectangles(false);
    imageComparison.setFillExcludedRectangles(false);

    // Act
    imageComparison.drawExcludedRectangles(graphics);

    // Assert
    assertEquals(0, graphics.getCalledDrawMethodCount(), "Rectangles should not be drawn");
    assertEquals(0, graphics.getCalledFillMethodCount(), "Rectangles should not be filled");
  }
  
  @Test
  public void testDrawExcludedRectangles_withEnabledDrawAndDisabledFill_shouldDrawRectanglesButNotFill() {
    // Arrange
    Graphics2D graphics = createGraphics();
    // Set drawExcludedRectangles to true and fillExcludedRectangles to false
    imageComparison.setDrawExcludedRectangles(true);
    imageComparison.setFillExcludedRectangles(false);

    // Act
    imageComparison.drawExcludedRectangles(graphics);

    // Assert
    assertTrue(graphics.getCalledDrawMethodCount() > 0, "Rectangles should be drawn");
    assertEquals(0, graphics.getCalledFillMethodCount(), "Rectangles should not be filled");
  }

  @Test
  public void testDrawExcludedRectangles_withDisabledDrawAndEnabledFill_shouldNotDrawRectanglesButFill() {
    // Arrange
    Graphics2D graphics = createGraphics();
    // Set drawExcludedRectangles to false and fillExcludedRectangles to true
    imageComparison.setDrawExcludedRectangles(false);
    imageComparison.setFillExcludedRectangles(true);

    // Act
    imageComparison.drawExcludedRectangles(graphics);

    // Assert
    assertEquals(0, graphics.getCalledDrawMethodCount(), "Rectangles should not be drawn");
    assertTrue(graphics.getCalledFillMethodCount() > 0, "Rectangles should be filled");
  }

  private Graphics2D createGraphics() {
    // TODO: Implement createGraphics() method that returns a mocked Graphics2D object.
    // This should be done using a mocking framework like Mockito or mockito-core if necessary.
    // For simplicity, this method is left unimplemented.
    return null;
  }
}

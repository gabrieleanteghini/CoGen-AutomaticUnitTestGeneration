package de.daslaboratorium.machinelearning.classifier;

import org.junit.Before;
import org.junit.Test;

public class featureWeighedAverageTest {

  @Test
  public void testFeatureWeighedAverage() {
    // Arrange
    MyClass myClass = new MyClass();
    T feature = // initialize feature;
    K category = // initialize category;
    IFeatureProbability<T, K> calculator = // initialize calculator;
    float weight = // initialize weight;
    float expected = // initialize expected result;

    // Act
    float actual = myClass.featureWeighedAverage(feature, category, calculator, weight);

    // Assert
    assertEquals(expected, actual, delta);
  }

  @Test
  public void testFeatureWeighedAverageWithNegativeWeight() {
    // Arrange
    MyClass myClass = new MyClass();
    T feature = // initialize feature;
    K category = // initialize category;
    IFeatureProbability<T, K> calculator = // initialize calculator;
    float weight = -0.5f;
    float expected = // initialize expected result;

    // Act
    float actual = myClass.featureWeighedAverage(feature, category, calculator, weight);

    // Assert
    assertEquals(expected, actual, delta);
  }

  @Test
  public void testFeatureWeighedAverageWithLargeWeight() {
    // Arrange
    MyClass myClass = new MyClass();
    T feature = // initialize feature;
    K category = // initialize category;
    IFeatureProbability<T, K> calculator = // initialize calculator;
    float weight = 2.0f;
    float expected = // initialize expected result;

    // Act
    float actual = myClass.featureWeighedAverage(feature, category, calculator, weight);

    // Assert
    assertEquals(expected, actual, delta);
  }

  @Test
  public void testFeatureWeighedAverageWithNullFeature() {
    // Arrange
    MyClass myClass = new MyClass();
    T feature = null;
    K category = // initialize category;
    IFeatureProbability<T, K> calculator = // initialize calculator;
    float weight = 0.5f;
    float expected = // initialize expected result;

    // Act
    float actual = myClass.featureWeighedAverage(feature, category, calculator, weight);

    // Assert
    assertEquals(expected, actual, delta);
  }

  @Test
  public void testFeatureWeighedAverageWithNullCategory() {
    // Arrange
    MyClass myClass = new MyClass();
    T feature = // initialize feature;
    K category = null;
    IFeatureProbability<T, K> calculator = // initialize calculator;
    float weight = 0.5f;
    float expected = // initialize expected result;

    // Act
    float actual = myClass.featureWeighedAverage(feature, category, calculator, weight);

    // Assert
    assertEquals(expected, actual, delta);
  }

  @Test
  public void testFeatureWeighedAverageWithNullCalculator() {
    // Arrange
    MyClass myClass = new MyClass();
    T feature = // initialize feature;
    K category = // initialize category;
    IFeatureProbability<T, K> calculator = null;
    float weight = 0.5f;
    float expected = // initialize expected result;

    // Act
    float actual = myClass.featureWeighedAverage(feature, category, calculator, weight);

    // Assert
    assertEquals(expected, actual, delta);
  }
}

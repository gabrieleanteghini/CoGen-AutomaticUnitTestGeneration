package com.hisen.filter;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class destroyTest {

  private CorsFilter corsFilter;

  @Before
  public void setUp() {
    corsFilter = new CorsFilter();
  }

  @AfterEach
  public void tearDown() {
    corsFilter = null;
  }

  @Test
  public void testDestroy() {
    assertDoesNotThrow(() -> {
      corsFilter.destroy();
    });
  }

}

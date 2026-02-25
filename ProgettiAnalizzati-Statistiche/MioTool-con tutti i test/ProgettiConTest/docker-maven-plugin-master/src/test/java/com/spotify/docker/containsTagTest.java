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

import com.spotify.docker.CompositeImageName;

public class containsTagTest {

  @Test
  public void testContainsTagWithoutTag() {
    assertFalse(CompositeImageName.containsTag("image"));
  }

  @Test
  public void testContainsTagWithCompositeTag() {
    assertTrue(CompositeImageName.containsTag("image:tag"));
  }

  @Test
  public void testContainsTagWithRegistryAndCompositeTag() {
    assertTrue(CompositeImageName.containsTag("registry/image:tag"));
  }

  @Test
  public void testContainsTagWithMultipleTags() {
    assertTrue(CompositeImageName.containsTag("image:tag:latest"));
  }

  @Test
  public void testContainsTagWithEmptyString() {
    assertFalse(CompositeImageName.containsTag(""));
  }

  @Test
  public void testContainsTagWithNull() {
    assertFalse(CompositeImageName.containsTag(null));
  }
    
  @Test
  public void testContainsTagWithCompositeTagAndRegistry() {
    assertTrue(CompositeImageName.containsTag("registry/image:tag"));
  }

  @Test
  public void testContainsTagWithCompositeTagAndRegistryAndPort() {
    assertTrue(CompositeImageName.containsTag("registry:5000/image:tag"));
  }

  @Test
  public void testContainsTagWithCompositeTagAndRegistryAndPortAndNamespace() {
    assertTrue(CompositeImageName.containsTag("registry:5000/namespace/image:tag"));
  }

  @Test
  public void testContainsTagWithCompositeTagAndRegistryAndNamespace() {
    assertTrue(CompositeImageName.containsTag("registry/namespace/image:tag"));
  }

  @Test
  public void testContainsTagWithoutTagAndRegistry() {
    assertFalse(CompositeImageName.containsTag("registry/image"));
  }

  @Test
  public void testContainsTagWithCompositeTagAndMoreTags() {
    assertTrue(CompositeImageName.containsTag("image:tag:latest:dev"));
  }

  @Test
  public void testContainsTagWithCompositeTagAndMultipleColon() {
    assertTrue(CompositeImageName.containsTag("image:name:tag"));
  }

  @Test
  public void testContainsTagWithLeadingAndTrailingSpaces() {
    assertTrue(CompositeImageName.containsTag("  image:tag  "));
  }

  @Test
  public void testContainsTagWithMultipleCompositeTags() {
    assertTrue(CompositeImageName.containsTag("image:tag1:tag2"));
  }
}

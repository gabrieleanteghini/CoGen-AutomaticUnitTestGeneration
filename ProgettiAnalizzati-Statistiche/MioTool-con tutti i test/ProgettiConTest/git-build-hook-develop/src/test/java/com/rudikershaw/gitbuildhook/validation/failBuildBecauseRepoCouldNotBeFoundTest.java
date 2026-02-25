package com.rudikershaw.gitbuildhook.validation;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class failBuildBecauseRepoCouldNotBeFoundTest {
  
  @Test
  void testFailBuildBecauseRepoCouldNotBeFound() {
    Exception exception = new Exception("Test Exception");
    
    GitRepositoryValidator validator = new GitRepositoryValidator() {
      public void testMethod() {
        try {
          failBuildBecauseRepoCouldNotBeFound(exception);
        } catch (MojoFailureException e) {
          assertEquals("Could not find or initialise a local git repository. A repository is required.", e.getMessage());
          assertEquals(exception, e.getCause());
        }
      }
    };
    
    validator.testMethod();
  }
  
  @Test
  void testFailBuildBecauseRepoCouldNotBeFoundWithNullException() {
    Exception exception = null;
    
    GitRepositoryValidator validator = new GitRepositoryValidator() {
      public void testMethod() {
        try {
          failBuildBecauseRepoCouldNotBeFound(exception);
        } catch (MojoFailureException e) {
          assertEquals("Could not find or initialise a local git repository. A repository is required.", e.getMessage());
          assertNull(e.getCause());
        }
      }
    };
    
    validator.testMethod();
  }
  
  @Test
  void testFailBuildBecauseRepoCouldNotBeFoundWithNonNullException() {
    Exception exception = new Exception("Test Exception");
    
    GitRepositoryValidator validator = new GitRepositoryValidator() {
      public void testMethod() {
        try {
          failBuildBecauseRepoCouldNotBeFound(exception);
        } catch (MojoFailureException e) {
          assertEquals("Could not find or initialise a local git repository. A repository is required.", e.getMessage());
          assertEquals(exception, e.getCause());
        }
      }
    };
    
    validator.testMethod();
  }
}

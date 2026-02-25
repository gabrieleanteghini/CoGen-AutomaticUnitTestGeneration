package com.rudikershaw.gitbuildhook;

import org.apache.commons.io.FileUtils;
import org.apache.maven.plugin.testing.MojoRule;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class executeTest {

    @Test
    void testExecute_SkipTrue_ShouldNotInitializeRepo() throws MojoFailureException {
        // Arrange
        InitialiseMojo mojo = new InitialiseMojo();
        mojo.skip = true;

        // Act
        mojo.execute();

        // Assert
        // Verify that getLog().debug() is called with the expected message
        verify(mojo.getLog()).debug("Skipping");
        // Verify that initialiseGitRepository() is not called
        verify(mojo, never()).initialiseGitRepository();
    }

    @Test
    void testExecute_RepoAlreadyInitialized_ShouldNotInitializeRepo() throws MojoFailureException {
        // Arrange
        InitialiseMojo mojo = spy(new InitialiseMojo());
        doReturn(true).when(mojo).isGitRepoInitialised();

        // Act
        mojo.execute();

        // Assert
        // Verify that getLog().info() is called with the expected message
        verify(mojo.getLog()).info("A Git repository is already initialized.");
        // Verify that initialiseGitRepository() is not called
        verify(mojo, never()).initialiseGitRepository();
    }

    @Test
    void testExecute_RepoNotInitialized_ShouldCallInitializeGitRepository() throws MojoFailureException {
        // Arrange
        InitialiseMojo mojo = spy(new InitialiseMojo());
        doReturn(false).when(mojo).isGitRepoInitialised();

        // Act
        mojo.execute();

        // Assert
        // Verify that initialiseGitRepository() is called
        verify(mojo).initialiseGitRepository();
    }
}

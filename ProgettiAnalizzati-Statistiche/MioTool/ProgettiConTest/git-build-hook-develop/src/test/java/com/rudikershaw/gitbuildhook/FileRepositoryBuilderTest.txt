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

public class FileRepositoryBuilderTest {

    @Test
    public void testFileRepositoryBuilder() {
        InitialiseMojo initialiseMojo = new InitialiseMojo();
        boolean actualResult = initialiseMojo.isGitRepoInitialised();
        assertFalse(actualResult);
    }

    @Test
    public void testFileRepositoryBuilderWithExistingGitRepo() {
        InitialiseMojo initialiseMojo = new InitialiseMojo();
        try {
          synchronized (ClassLock.class) {
              Git.init().setDirectory(initialiseMojo.getProject().getBasedir()).call();
          }
        } catch (final GitAPIException e) {
            e.printStackTrace();
        }
        boolean actualResult = initialiseMojo.isGitRepoInitialised();
        assertTrue(actualResult);
    }

    @Test
    public void testFileRepositoryBuilderWithInvalidGitRepo() {
        InitialiseMojo initialiseMojo = new InitialiseMojo();
        initialiseMojo.getProject().getBasedir().getParent();
        boolean actualResult = initialiseMojo.isGitRepoInitialised();
        assertFalse(actualResult);
    }
}

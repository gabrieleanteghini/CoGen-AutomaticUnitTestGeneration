package com.rudikershaw.gitbuildhook;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class isGitRepoInitialisedTest {

    @Test
    public void testIsGitRepoInitialised_ReturnsFalse_WhenGitDirIsNull() {
        MavenProject project = new MavenProject();
        InitialiseMojo mojo = new InitialiseMojo();
        mojo.setProject(project);

        boolean result = mojo.isGitRepoInitialised();

        assertFalse(result);
    }

    @Test
    public void testIsGitRepoInitialised_ReturnsTrue_WhenGitDirIsNotNull() {
        MavenProject project = new MavenProject();
        project.setBasedir("/path/to/git/repo");
        InitialiseMojo mojo = new InitialiseMojo();
        mojo.setProject(project);

        boolean result = mojo.isGitRepoInitialised();

        assertTrue(result);
    }

    @Test
    public void testIsGitRepoInitialised_ReturnsFalse_WhenGitDirIsNotSet() {
        MavenProject project = new MavenProject();
        InitialiseMojo mojo = new InitialiseMojo();
        mojo.setProject(project);

        boolean result = mojo.isGitRepoInitialised();

        assertFalse(result);
    }

    @Test
    public void testIsGitRepoInitialised_ReturnsFalse_WhenGitDirIsEmpty() {
        MavenProject project = new MavenProject();
        project.setBasedir("");
        InitialiseMojo mojo = new InitialiseMojo();
        mojo.setProject(project);

        boolean result = mojo.isGitRepoInitialised();

        assertFalse(result);
    }

    @Test
    public void testIsGitRepoInitialised_ReturnsFalse_WhenGitDirDoesNotExist() {
        MavenProject project = new MavenProject();
        project.setBasedir("/non/existent/path");
        InitialiseMojo mojo = new InitialiseMojo();
        mojo.setProject(project);

        boolean result = mojo.isGitRepoInitialised();

        assertFalse(result);
    }
}

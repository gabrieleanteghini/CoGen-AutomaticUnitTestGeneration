package com.rudikershaw.gitbuildhook.validation;

import org.apache.commons.io.FileUtils;
import org.apache.maven.plugin.testing.MojoRule;
import org.apache.maven.project.MavenProject;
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

public class validateGitRepositoryTest {

    @Test
    public void validateGitRepository_ShouldNotThrowExceptionWhenValidGitRepositoryExists() {
        MavenProject project = new MavenProject();
        project.setBasedir("/path/to/git/repository");

        GitRepositoryValidator validator = new GitRepositoryValidator() {
            @Override
            protected void failBuildBecauseRepoCouldNotBeFound(Exception e) throws MojoFailureException {
                fail("Unexpected invocation of failBuildBecauseRepoCouldNotBeFound");
            }
        };

        assertDoesNotThrow(() -> validator.validateGitRepository(project));
    }

    @Test
    public void validateGitRepository_ShouldThrowExceptionWhenNoGitRepositoryExists() {
        MavenProject project = new MavenProject();
        project.setBasedir("/path/to/nonexistent/directory");

        GitRepositoryValidator validator = new GitRepositoryValidator() {
            @Override
            protected void failBuildBecauseRepoCouldNotBeFound(Exception e) throws MojoFailureException {
                assertNotNull(e);
                assertEquals("Could not find or initialise a local git repository. A repository is required.", e.getMessage());
                throw new MojoFailureException("Git repository could not be found");
            }
        };

        assertThrows(MojoFailureException.class, () -> validator.validateGitRepository(project));
    }

    @Test
    public void validateGitRepository_ShouldNotThrowExceptionWhenNestedGitRepositoryExists() {
        MavenProject project = new MavenProject();
        project.setBasedir("/path/to/git/repository");

        GitRepositoryValidator validator = new GitRepositoryValidator() {
            @Override
            protected void failBuildBecauseRepoCouldNotBeFound(Exception e) throws MojoFailureException {
                fail("Unexpected invocation of failBuildBecauseRepoCouldNotBeFound");
            }
        };

        assertDoesNotThrow(() -> validator.validateGitRepository(project));
    }

    @Test
    public void validateGitRepository_ShouldThrowExceptionWhenNonexistentNestedGitRepositoryExists() {
        MavenProject project = new MavenProject();
        project.setBasedir("/path/to/nonexistent/directory");

        GitRepositoryValidator validator = new GitRepositoryValidator() {
            @Override
            protected void failBuildBecauseRepoCouldNotBeFound(Exception e) throws MojoFailureException {
                assertNotNull(e);
                assertEquals("Could not find or initialise a local git repository. A repository is required.", e.getMessage());
                throw new MojoFailureException("Git repository could not be found");
            }
        };

        assertThrows(MojoFailureException.class, () -> validator.validateGitRepository(project));
    }
}

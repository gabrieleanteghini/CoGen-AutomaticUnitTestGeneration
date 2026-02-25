package com.rudikershaw.gitbuildhook.validation;

@Test
public void testFileRepositoryBuilder() {
    assertDoesNotThrow(() -> new FileRepositoryBuilder());

    assertThrows(MojoFailureException.class, () -> {
        GitRepositoryValidator validator = new GitRepositoryValidator() {};
        validator.validateGitRepository(null);
    });

    assertThrows(MojoFailureException.class, () -> {
        GitRepositoryValidator validator = new GitRepositoryValidator() {
            @Override
            protected void failBuildBecauseRepoCouldNotBeFound(Exception e) throws MojoFailureException {
                throw new MojoFailureException("Custom error message", e);
            }
        };
        MavenProject project = new MavenProject();
        validator.validateGitRepository(project);
    });

    assertDoesNotThrow(() -> {
        GitRepositoryValidator validator = new GitRepositoryValidator() {};
        MavenProject project = new MavenProject();
        FileRepositoryBuilder repoBuilder = new FileRepositoryBuilder();
        repoBuilder.setGitDir(new File("path/to/git/repo"));
        validator.validateGitRepository(project);
    });

    assertThrows(MojoFailureException.class, () -> {
        GitRepositoryValidator validator = new GitRepositoryValidator() {
            @Override
            protected void failBuildBecauseRepoCouldNotBeFound(Exception e) throws MojoFailureException {
                throw new MojoFailureException("Custom error message", e);
            }
        };
        MavenProject project = new MavenProject();
        validator.validateGitRepository(project);
    });
}
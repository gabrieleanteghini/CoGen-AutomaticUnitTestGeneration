package com.rudikershaw.gitbuildhook;

@Test
void testInitialiseGitRepository() {
    MavenProject project = new MavenProject();
    InitialiseMojo mojo = new InitialiseMojo();
    mojo.setProject(project);
    try {
        mojo.initialiseGitRepository();
    } catch (MojoFailureException e) {
        fail("Failed to initialise git repository.");
    }
    
    project = new MavenProject();
    mojo = new InitialiseMojo();
    mojo.setProject(project);
    FileRepositoryBuilder mockBuilder = mock(FileRepositoryBuilder.class);
    GitDir mockGitDir = mock(GitDir.class);
    when(mockBuilder.getGitDir()).thenReturn(mockGitDir);
    try {
        mojo.initialiseGitRepository();
        fail("Should have thrown MojoFailureException");
    } catch (MojoFailureException e) {
        assertEquals("Tried to initialize a Git repository, but a repository already exists.", e.getMessage());
    }
    
    project = new MavenProject();
    mojo = new InitialiseMojo();
    mojo.setProject(project);
    Git mockGit = mock(Git.class);
    when(mockGit.init()).thenThrow(new GitAPIException("Failed to create git repository."));
    try {
        mojo.initialiseGitRepository();
        fail("Should have thrown MojoFailureException");
    } catch (MojoFailureException e) {
        assertEquals("Could not initialise a local git repository.", e.getMessage());
        assertEquals("Failed to create git repository.", e.getCause().getMessage());
    }

    project = new MavenProject();
    mojo = new InitialiseMojo();
    mojo.setProject(project);
    mockGit = mock(Git.class);
    when(mockGit.init()).thenReturn(mock(Repository.class));
    try {
        mojo.initialiseGitRepository();
    } catch (MojoFailureException e) {
        fail("Failed to initialise git repository.");
    }
    assertTrue(mojo.isGitRepoInitialised());
}
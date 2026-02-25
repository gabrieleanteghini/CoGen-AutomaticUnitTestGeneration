package com.rudikershaw.gitbuildhook;

@Test
public void testInstallGitHook_withValidHookName_shouldInstallHook() {
    InstallMojo installMojo = new InstallMojo();
    String hookName = "pre-commit";
    String filePath = "path/to/hook/script.sh";
    String hooksDirectory = "path/to/hooks/directory";

    installMojo.installGitHook(hookName, filePath, hooksDirectory);

    assertTrue(Paths.get(hooksDirectory, hookName).toFile().exists());
}

@Test
public void testInstallGitHook_withInvalidHookName_shouldThrowMojoFailureException() {
    InstallMojo installMojo = new InstallMojo();
    String hookName = "invalid-hook";
    String filePath = "path/to/hook/script.sh";
    String hooksDirectory = "path/to/hooks/directory";

    assertThrows(MojoFailureException.class,
            () -> installMojo.installGitHook(hookName, filePath, hooksDirectory));
}

@Test
public void testInstallGitHook_withValidFilePath_shouldCopyFromFile() {
    InstallMojo installMojo = new InstallMojo();
    String hookName = "pre-commit";
    String filePath = "path/to/hook/script.sh";
    String hooksDirectory = "path/to/hooks/directory";

    installMojo.installGitHook(hookName, filePath, hooksDirectory);

    // Add assertions here to check if the file was copied correctly
}

@Test
public void testInstallGitHook_withInvalidFilePath_shouldCopyFromClasspath() {
    InstallMojo installMojo = new InstallMojo();
    String hookName = "pre-commit";
    String filePath = "nonexistent/script.sh";
    String hooksDirectory = "path/to/hooks/directory";

    installMojo.installGitHook(hookName, filePath, hooksDirectory);

    // Add assertions here to check if the file was copied correctly from the classpath
}

@Test
public void testInstallGitHook_withNullFilePath_shouldNotCopy() {
    InstallMojo installMojo = new InstallMojo();
    String hookName = "pre-commit";
    String filePath = null;
    String hooksDirectory = "path/to/hooks/directory";

    installMojo.installGitHook(hookName, filePath, hooksDirectory);

    // Add assertions here to check that no file was copied
}
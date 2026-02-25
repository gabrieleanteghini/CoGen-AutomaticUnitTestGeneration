package com.rudikershaw.gitbuildhook;

@Test
public void testCopyFromClasspath_withExistingFile_shouldCopySuccessfully() {
    // Arrange
    String filePath = "test-file.txt";
    String gitHookPathStr = "hooks/test-file.txt";

    // Act
    InstallMojo installMojo = new InstallMojo();
    installMojo.copyFromClasspath(filePath, gitHookPathStr);

    // Assert
    // Verify that the file was copied successfully by checking if it exists in the destination directory
    assertTrue(Paths.get(gitHookPathStr).toFile().exists());
    // Verify that the file is executable
    assertTrue(Paths.get(gitHookPathStr).toFile().canExecute());
}

@Test
public void testCopyFromClasspath_withNonExistingFile_shouldNotCopy() {
    // Arrange
    String filePath = "non-existing-file.txt";
    String gitHookPathStr = "hooks/non-existing-file.txt";

    // Act
    InstallMojo installMojo = new InstallMojo();
    installMojo.copyFromClasspath(filePath, gitHookPathStr);

    // Assert
    // Verify that the file was not copied by checking if it exists in the destination directory
    assertFalse(Paths.get(gitHookPathStr).toFile().exists());
}

@Test
public void testCopyFromClasspath_withExistingFileOnClasspath_shouldCopySuccessfully() {
    // Arrange
    String filePath = "existing-file.txt";
    String gitHookPathStr = "hooks/existing-file.txt";

    // Act
    InstallMojo installMojo = new InstallMojo();
    installMojo.copyFromClasspath(filePath, gitHookPathStr);

    // Assert
    // Verify that the file was copied successfully by checking if it exists in the destination directory
    assertTrue(Paths.get(gitHookPathStr).toFile().exists());
    // Verify that the file is executable
    assertTrue(Paths.get(gitHookPathStr).toFile().canExecute());
}

@Test
public void testCopyFromClasspath_withNullFilePath_shouldNotCopy() {
    // Arrange
    String filePath = null;
    String gitHookPathStr = "hooks/file.txt";

    // Act
    InstallMojo installMojo = new InstallMojo();
    installMojo.copyFromClasspath(filePath, gitHookPathStr);

    // Assert
    // Verify that the file was not copied by checking if it exists in the destination directory
    assertFalse(Paths.get(gitHookPathStr).toFile().exists());
}

@Test
public void testCopyFromClasspath_withNonExistingFileOnClasspath_shouldNotCopy() {
    // Arrange
    String filePath = "non-existing-file.txt";
    String gitHookPathStr = "hooks/non-existing-file.txt";

    // Act
    InstallMojo installMojo = new InstallMojo();
    installMojo.copyFromClasspath(filePath, gitHookPathStr);

    // Assert
    // Verify that the file was not copied by checking if it exists in the destination directory
    assertFalse(Paths.get(gitHookPathStr).toFile().exists());
}
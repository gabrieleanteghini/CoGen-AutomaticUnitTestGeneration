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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class copyFromFileTest {

    @Test
    public void testCopyFromFile() {
        // Test case 1: file is successfully copied
        String filePath = "testFile.txt";
        String gitHookPathStr = "hooksDirectory/testFile.txt";

        // Call the method to be tested
        InstallMojo installMojo = new InstallMojo();
        installMojo.copyFromFile(filePath, gitHookPathStr);

        // Verify the file is copied successfully
        assertTrue(Files.exists(Paths.get(gitHookPathStr)));

        // Test case 2: invalid file path
        filePath = "invalidFile.txt";
        gitHookPathStr = "hooksDirectory/testFile.txt";

        // Call the method to be tested
        installMojo.copyFromFile(filePath, gitHookPathStr);

        // Verify the file is not copied
        assertFalse(Files.exists(Paths.get(gitHookPathStr)));

        // Test case 3: unable to move file
        filePath = "testFile.txt";
        gitHookPathStr = "/invalid/hooksDirectory/testFile.txt";

        // Call the method to be tested
        installMojo.copyFromFile(filePath, gitHookPathStr);

        // Verify the file is not copied
        assertFalse(Files.exists(Paths.get(gitHookPathStr)));
    }
}

package com.rudikershaw.gitbuildhook.hook.type;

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

public class isValidHookNameTest {

    @Test
    void testIsValidHookName_ShouldReturnTrue_WhenValidHookNameProvided() {
        assertTrue(GitHookType.isValidHookName("pre-commit"));
        assertTrue(GitHookType.isValidHookName("pre-merge-commit"));
        assertTrue(GitHookType.isValidHookName("pre-push"));
        assertTrue(GitHookType.isValidHookName("pre-rebase"));
        assertTrue(GitHookType.isValidHookName("commit-msg"));
        assertTrue(GitHookType.isValidHookName("prepare-commit-msg"));
        assertTrue(GitHookType.isValidHookName("update"));
        assertTrue(GitHookType.isValidHookName("post-update"));
        assertTrue(GitHookType.isValidHookName("applypatch-msg"));
        assertTrue(GitHookType.isValidHookName("pre-applypatch"));
        assertTrue(GitHookType.isValidHookName("post-merge"));
        assertTrue(GitHookType.isValidHookName("post-applypatch"));
        assertTrue(GitHookType.isValidHookName("post-commit"));
        assertTrue(GitHookType.isValidHookName("post-checkout"));
        assertTrue(GitHookType.isValidHookName("pre-receive"));
        assertTrue(GitHookType.isValidHookName("proc-receive"));
        assertTrue(GitHookType.isValidHookName("post-receive"));
        assertTrue(GitHookType.isValidHookName("reference-transaction"));
        assertTrue(GitHookType.isValidHookName("push-to-checkout"));
        assertTrue(GitHookType.isValidHookName("pre-auto-gc"));
        assertTrue(GitHookType.isValidHookName("post-rewrite"));
        assertTrue(GitHookType.isValidHookName("sendemail-validate"));
        assertTrue(GitHookType.isValidHookName("fsmonitor-watchman"));
        assertTrue(GitHookType.isValidHookName("p4-changelist"));
        assertTrue(GitHookType.isValidHookName("p4-prepare-changelist"));
        assertTrue(GitHookType.isValidHookName("p4-post-changelist"));
        assertTrue(GitHookType.isValidHookName("p4-pre-submit"));
        assertTrue(GitHookType.isValidHookName("post-index-change"));

        // Additional tests
        assertTrue(GitHookType.isValidHookName("PRE-COMMIT"));
        assertTrue(GitHookType.isValidHookName("PRE-MERGE-COMMIT"));
        assertTrue(GitHookType.isValidHookName("PRE-PUSH"));
        assertTrue(GitHookType.isValidHookName("PRE-REBASE"));
        assertTrue(GitHookType.isValidHookName("COMMIT-MSG"));
        assertTrue(GitHookType.isValidHookName("PREPARE-COMMIT-MSG"));
        assertTrue(GitHookType.isValidHookName("UPDATE"));
        assertTrue(GitHookType.isValidHookName("POST-UPDATE"));
        assertTrue(GitHookType.isValidHookName("APPLYPATCH-MSG"));
        assertTrue(GitHookType.isValidHookName("PRE-APPLYPATCH"));
        assertTrue(GitHookType.isValidHookName("POST-MERGE"));
        assertTrue(GitHookType.isValidHookName("POST-APPLYPATCH"));
        assertTrue(GitHookType.isValidHookName("POST-COMMIT"));
        assertTrue(GitHookType.isValidHookName("POST-CHECKOUT"));
        assertTrue(GitHookType.isValidHookName("PRE-RECEIVE"));
        assertTrue(GitHookType.isValidHookName("PROC-RECEIVE"));
        assertTrue(GitHookType.isValidHookName("POST-RECEIVE"));
        assertTrue(GitHookType.isValidHookName("REFERENCE-TRANSACTION"));
        assertTrue(GitHookType.isValidHookName("PUSH-TO-CHECKOUT"));
        assertTrue(GitHookType.isValidHookName("PRE-AUTO-GC"));
        assertTrue(GitHookType.isValidHookName("POST-REWRITE"));
        assertTrue(GitHookType.isValidHookName("SENDEMAIL-VALIDATE"));
        assertTrue(GitHookType.isValidHookName("FSMONITOR-WATCHMAN"));
        assertTrue(GitHookType.isValidHookName("P4-CHANGELIST"));
        assertTrue(GitHookType.isValidHookName("P4-PREPARE-CHANGELIST"));
        assertTrue(GitHookType.isValidHookName("P4-POST-CHANGELIST"));
        assertTrue(GitHookType.isValidHookName("P4-PRE-SUBMIT"));
        assertTrue(GitHookType.isValidHookName("POST-INDEX-CHANGE"));
    }

    @Test
    void testIsValidHookName_ShouldReturnFalse_WhenInvalidHookNameProvided() {
        assertFalse(GitHookType.isValidHookName("invalid-hook"));
        assertFalse(GitHookType.isValidHookName("precommit"));
        assertFalse(GitHookType.isValidHookName("123"));
        assertFalse(GitHookType.isValidHookName(""));
        assertFalse(GitHookType.isValidHookName("INVALID-HOOK"));
        assertFalse(GitHookType.isValidHookName("PRECOMMIT"));
        assertFalse(GitHookType.isValidHookName("123"));
        assertFalse(GitHookType.isValidHookName(" "));
        assertFalse(GitHookType.isValidHookName(null));
    }
}

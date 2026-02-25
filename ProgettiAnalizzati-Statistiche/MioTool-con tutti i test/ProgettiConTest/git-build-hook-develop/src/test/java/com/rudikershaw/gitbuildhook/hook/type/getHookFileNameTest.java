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

public class getHookFileNameTest {

    @Test
    public void testGetHookFileName() {
        GitHookType preCommit = GitHookType.PRE_COMMIT;
        assertEquals("pre-commit", preCommit.getHookFileName());

        GitHookType preMergeCommit = GitHookType.PRE_MERGE_COMMIT;
        assertEquals("pre-merge-commit", preMergeCommit.getHookFileName());

        GitHookType prePush = GitHookType.PRE_PUSH;
        assertEquals("pre-push", prePush.getHookFileName());

        GitHookType preRebase = GitHookType.PRE_REBASE;
        assertEquals("pre-rebase", preRebase.getHookFileName());

        GitHookType commitMsg = GitHookType.COMMIT_MSG;
        assertEquals("commit-msg", commitMsg.getHookFileName());

        GitHookType prepareCommitMsg = GitHookType.PREPARE_COMMIT_MSG;
        assertEquals("prepare-commit-msg", prepareCommitMsg.getHookFileName());

        GitHookType update = GitHookType.UPDATE;
        assertEquals("update", update.getHookFileName());

        GitHookType postUpdate = GitHookType.POST_UPDATE;
        assertEquals("post-update", postUpdate.getHookFileName());

        GitHookType applyPatchMsg = GitHookType.APPLYPATCH_MSG;
        assertEquals("applypatch-msg", applyPatchMsg.getHookFileName());

        GitHookType preApplyPatch = GitHookType.PRE_APPLYPATCH;
        assertEquals("pre-applypatch", preApplyPatch.getHookFileName());

        GitHookType postMerge = GitHookType.POST_MERGE;
        assertEquals("post-merge", postMerge.getHookFileName());

        GitHookType postApplyPatch = GitHookType.POST_APPLYPATCH;
        assertEquals("post-applypatch", postApplyPatch.getHookFileName());

        GitHookType postCommit = GitHookType.POST_COMMIT;
        assertEquals("post-commit", postCommit.getHookFileName());

        GitHookType postCheckout = GitHookType.POST_CHECKOUT;
        assertEquals("post-checkout", postCheckout.getHookFileName());

        GitHookType preReceive = GitHookType.PRE_RECEIVE;
        assertEquals("pre-receive", preReceive.getHookFileName());

        GitHookType procReceive = GitHookType.PROC_RECEIVE;
        assertEquals("proc-receive", procReceive.getHookFileName());

        GitHookType postReceive = GitHookType.POST_RECEIVE;
        assertEquals("post-receive", postReceive.getHookFileName());

        GitHookType referenceTransaction = GitHookType.REFERENCE_TRANSACTION;
        assertEquals("reference-transaction", referenceTransaction.getHookFileName());

        GitHookType pushToCheckout = GitHookType.PUSH_TO_CHECKOUT;
        assertEquals("push-to-checkout", pushToCheckout.getHookFileName());

        GitHookType preAutoGc = GitHookType.PRE_AUTO_GC;
        assertEquals("pre-auto-gc", preAutoGc.getHookFileName());

        GitHookType postRewrite = GitHookType.POST_REWRITE;
        assertEquals("post-rewrite", postRewrite.getHookFileName());

        GitHookType sendEmailValidate = GitHookType.SENDEMAIL_VALIDATE;
        assertEquals("sendemail-validate", sendEmailValidate.getHookFileName());

        GitHookType fsmonitorWatchman = GitHookType.FSMONITOR_WATCHMAN;
        assertEquals("fsmonitor-watchman", fsmonitorWatchman.getHookFileName());

        GitHookType p4Changelist = GitHookType.P4_CHANGELIST;
        assertEquals("p4-changelist", p4Changelist.getHookFileName());

        GitHookType p4PrepareChangelist = GitHookType.P4_PREPARE_CHANGELIST;
        assertEquals("p4-prepare-changelist", p4PrepareChangelist.getHookFileName());

        GitHookType p4PostChangelist = GitHookType.P4_POST_CHANGELIST;
        assertEquals("p4-post-changelist", p4PostChangelist.getHookFileName());

        GitHookType p4PreSubmit = GitHookType.P4_PRE_SUBMIT;
        assertEquals("p4-pre-submit", p4PreSubmit.getHookFileName());

        GitHookType postIndexChange = GitHookType.POST_INDEX_CHANGE;
        assertEquals("post-index-change", postIndexChange.getHookFileName());
    }
}
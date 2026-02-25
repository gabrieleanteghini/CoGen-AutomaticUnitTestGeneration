package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class getRecordsFilteredTest {

    @Test
    public void testGetRecordsFiltered() {
        PageResultCommand<String> pageResultCommand = new PageResultCommand<>();
        Integer expected = 10;
        pageResultCommand.setRecordsFiltered(expected);

        Integer actual = pageResultCommand.getRecordsFiltered();

        assertEquals(expected, actual);
    }
}

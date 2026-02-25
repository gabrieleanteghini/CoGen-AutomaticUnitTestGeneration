package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getRecordsTotalTest {

    private PageResultCommand<String> pageResultCommand;

    @BeforeEach
    public void setUp() {
        pageResultCommand = new PageResultCommand<>();
    }

    @Test
    public void testGetRecordsTotal() {
        // Set up
        Integer expectedTotal = 10;
        pageResultCommand.setRecordsTotal(expectedTotal);

        // Test
        Integer actualTotal = pageResultCommand.getRecordsTotal();

        // Verify
        assertEquals(expectedTotal, actualTotal);
    }
}

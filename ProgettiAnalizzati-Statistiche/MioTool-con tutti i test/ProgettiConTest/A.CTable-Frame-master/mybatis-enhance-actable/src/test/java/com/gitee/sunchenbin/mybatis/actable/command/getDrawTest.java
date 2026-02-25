package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getDrawTest {
    private PageResultCommand<Integer> pageResultCommand;

    @BeforeEach
    void setUp() {
        pageResultCommand = new PageResultCommand<>();
    }

    @Test
    void testGetDraw() {
        // Set up
        Integer expected = 10;
        pageResultCommand.setDraw(expected);

        // Verify
        Integer actual = pageResultCommand.getDraw();
        assertEquals(expected, actual);
    }
}

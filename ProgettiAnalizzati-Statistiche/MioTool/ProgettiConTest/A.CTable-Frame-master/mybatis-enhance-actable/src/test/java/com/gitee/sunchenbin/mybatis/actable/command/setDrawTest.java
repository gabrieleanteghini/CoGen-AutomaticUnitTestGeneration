package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setDrawTest {

    @Test
    public void testSetDraw() {
        // Given
        PageResultCommand<Integer> pageResultCommand = new PageResultCommand<>();
        Integer draw = 5;
        
        // When
        pageResultCommand.setDraw(draw);
        
        // Then
        Integer result = pageResultCommand.getDraw();
        assertEquals(draw, result);
    }
}

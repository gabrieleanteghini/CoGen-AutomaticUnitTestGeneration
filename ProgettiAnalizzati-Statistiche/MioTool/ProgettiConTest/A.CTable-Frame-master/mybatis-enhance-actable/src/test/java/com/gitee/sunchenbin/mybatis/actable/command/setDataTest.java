package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setDataTest {

    @Test
    public void testDataIsNull() {
        PageResultCommand<String> resultCommand = new PageResultCommand<>();
        resultCommand.setData(null);
        assertNull(resultCommand.getData());
    }


}

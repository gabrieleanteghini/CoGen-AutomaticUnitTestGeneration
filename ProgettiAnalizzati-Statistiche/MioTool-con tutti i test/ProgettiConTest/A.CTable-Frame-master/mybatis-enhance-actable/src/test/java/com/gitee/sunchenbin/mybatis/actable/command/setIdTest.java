package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setIdTest {

    private SaveOrUpdateDataCommand saveOrUpdateDataCommand;

    @BeforeEach
    public void setUp() {
        saveOrUpdateDataCommand = new SaveOrUpdateDataCommand();
    }

    @Test
    public void testSetId() {
        Long id = 1L;
        saveOrUpdateDataCommand.setId(id);

        assertEquals(id, saveOrUpdateDataCommand.getId());
    }

}

package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getIdTest {

    SaveOrUpdateDataCommand command;

    @BeforeEach
    void setUp() {
        command = new SaveOrUpdateDataCommand();
    }

    @Test
    void testGetId() {
        // Test when id is null
        assertNull(command.getId());

        // Test when id is set
        Long id = 12345L;
        command.setId(id);
        assertEquals(id, command.getId());
    }
}

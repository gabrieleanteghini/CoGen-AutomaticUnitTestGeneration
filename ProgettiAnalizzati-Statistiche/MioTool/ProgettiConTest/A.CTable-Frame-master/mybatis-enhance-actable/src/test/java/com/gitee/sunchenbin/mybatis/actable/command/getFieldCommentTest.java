package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getFieldCommentTest {

    private CreateTableParam createTableParam;

    @BeforeEach
    public void setUp() {
        createTableParam = new CreateTableParam();
        createTableParam.setFieldComment("Test field comment");
    }

    @Test
    public void testGetFieldComment() {
        String fieldComment = createTableParam.getFieldComment();
        assertEquals("Test field comment", fieldComment);
    }
}

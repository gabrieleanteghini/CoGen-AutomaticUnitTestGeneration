package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setFieldCommentTest {
  
    private CreateTableParam tableParam;

    @BeforeEach
    public void setUp() {
        tableParam = new CreateTableParam();
    }
  
    // Test case for setting field comment
    @Test
    public void testSetFieldComment() {
        String fieldComment = "This is a comment.";
        tableParam.setFieldComment(fieldComment);
        assertEquals(fieldComment, tableParam.getFieldComment());
    }
}

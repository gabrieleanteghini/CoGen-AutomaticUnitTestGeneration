package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setColumn_commentTest {

    private SysMysqlColumns sysMysqlColumns;

    @BeforeEach
    void setUp() {
        sysMysqlColumns = new SysMysqlColumns();
    }

    @Test
    void setColumnComment_ValidComment_SetsColumnComment() {
        // Arrange
        String columnComment = "Test comment";

        // Act
        sysMysqlColumns.setColumn_comment(columnComment);

        // Assert
        assertEquals(columnComment, sysMysqlColumns.getColumn_comment());
    }
}

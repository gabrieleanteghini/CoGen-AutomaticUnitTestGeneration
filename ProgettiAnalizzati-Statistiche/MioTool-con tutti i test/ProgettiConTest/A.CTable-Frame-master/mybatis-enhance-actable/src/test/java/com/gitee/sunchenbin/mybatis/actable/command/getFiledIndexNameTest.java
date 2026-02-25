package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class getFiledIndexNameTest {

    @Test
    public void testGetFiledIndexName() {
        // Arrange
        CreateTableParam createTableParam = new CreateTableParam();
        createTableParam.setFiledIndexName("indexName");

        // Act
        String expected = "indexName";
        String actual = createTableParam.getFiledIndexName();

        // Assert
        assertEquals(expected, actual);
    }

}

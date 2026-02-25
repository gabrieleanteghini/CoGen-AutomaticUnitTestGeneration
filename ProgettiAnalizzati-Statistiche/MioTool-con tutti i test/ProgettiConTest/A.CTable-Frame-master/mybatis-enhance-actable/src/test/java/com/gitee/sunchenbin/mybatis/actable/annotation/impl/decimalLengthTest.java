package com.gitee.sunchenbin.mybatis.actable.annotation.impl;
import org.junit.jupiter.api.*;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class decimalLengthTest {

    @Test
    public void testDecimalLength() {
        // Arrange
        ColumnImpl column = new ColumnImpl();

        // Act
        int result = column.decimalLength();

        // Assert
        assertEquals(0, result);
    }

}

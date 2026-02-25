package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.*;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class commentTest {

    @Test
    public void comment() {
        // Test case 1
        {
            // Given
            ColumnImpl column = new ColumnImpl();

            // When
            String result = column.comment();

            // Then
            assertEquals("", result);
        }

        // Test case 2
        {
            // Given
            ColumnImpl column = new ColumnImpl();

            // When
            String result = column.comment();

            // Then
            assertEquals("", result);
        }

        // Test case 3
        {
            // Given
            ColumnImpl column = new ColumnImpl();

            // When
            String result = column.comment();

            // Then
            assertEquals("", result);
        }
    }
}

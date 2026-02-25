package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getFieldNameTest {

  @Test
  public void testGetFieldName() {
    // Given
    CreateTableParam param = new CreateTableParam();
    param.setFieldName("fieldName");

    // When
    String fieldName = param.getFieldName();

    // Then
    assertEquals("fieldName", fieldName);
  }

}

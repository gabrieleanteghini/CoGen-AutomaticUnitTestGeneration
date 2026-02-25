package com.gitee.sunchenbin.mybatis.actable.annotation.impl;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class isAutoIncrementTest {
  
  @Test
  public void testIsAutoIncrementReturnsFalseByDefault() {
    ColumnImpl column = new ColumnImpl();
    assertFalse(column.isAutoIncrement());
  }
}

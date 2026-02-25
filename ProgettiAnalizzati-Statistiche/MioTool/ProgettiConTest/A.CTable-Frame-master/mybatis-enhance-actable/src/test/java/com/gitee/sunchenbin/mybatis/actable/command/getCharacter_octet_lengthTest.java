package com.gitee.sunchenbin.mybatis.actable.command;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class getCharacter_octet_lengthTest {

	@Test
	public void testGetCharacter_octet_length() {
		SysMysqlColumns sysMysqlColumns = new SysMysqlColumns();
		sysMysqlColumns.setCharacter_octet_length("100");
		String result = sysMysqlColumns.getCharacter_octet_length();
		assertEquals("100", result);
	}

}

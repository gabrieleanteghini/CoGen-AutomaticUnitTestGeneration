package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class insertSelectiveTest {

    private UserMapper userMapper;

    @Before
    public void setUp() {
        userMapper = new UserMapperImpl();
    }

    @AfterEach
    public void tearDown() {
        // Clean up any data that was inserted during the tests
    }

    @Test
    public void testInsertSelective() {
        User record = new User();
        // Set the properties of the User record object here

        int result = userMapper.insertSelective(record);

        assertEquals(1, result);
        // Verify the inserted record in the database here
    }
}

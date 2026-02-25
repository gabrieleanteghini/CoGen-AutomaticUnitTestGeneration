package com.hisen.dao;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class deleteByExampleTest {

    private UserMapper userMapper;

    @Before
    public void setUp() {
        userMapper = new UserMapper(); // replace this with your implementation
    }

    @Test
    public void testDeleteByExample() {
        UserExample example = new UserExample(); // create example object
        // set properties of the example object
        
        int result = userMapper.deleteByExample(example); // call the method
        
        // add assertions to verify the result
        assertEquals(expected, result);
    }
}

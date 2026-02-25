package com.hisen.dao;

// your code
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class insertTest {
  
  private UserMapper userMapper;
  
  @Before
  public void setUp() {
    // Create an instance of UserMapper using your preferred method
    // e.g., userMapper = new UserMapperImpl();
  }

  @Test
  public void testInsert() {
    // Prepare test data
    User record = new User();
    // Set the required properties of record for the test

    // Perform the insert operation
    int result = userMapper.insert(record);

    // Verify the result
    assertEquals(1, result);
    // Add more assertions as needed based on your requirements
  }
  
  // Add more test methods for other methods if needed
  
  @AfterEach
  public void tearDown() {
    // Clean up after each test if necessary
  }
}

// your code

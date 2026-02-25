package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class listTest {

    private BookController bookController;

    @Before
    public void setUp() {
        bookController = new BookController();
    }

    @Test
    public void testListReturnsListPage() {
        Model model = new Model();
        String result = bookController.list(model);
        assertEquals("list", result);
    }

    @Test
    public void testListAddsBooksToList() {
        Model model = new Model();
        bookController.list(model);
        assertTrue(model.containsAttribute("books"));
    }

    @Test
    public void testListReturnsNonNullResult() {
        Model model = new Model();
        String result = bookController.list(model);
        assertNotNull(result);
    }
}

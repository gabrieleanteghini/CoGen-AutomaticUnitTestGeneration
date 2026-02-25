package com.hisen.web;

import org.junit.jupiter.api.Before;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class detailTest {

    private BookController bookController;

    @Mock
    private BookService bookService;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
        bookController = new BookController();
    }

    @Test
    void testDetail() {
        Long bookId = 1L;
        Book book = new Book();
        Model model = mock(Model.class);

        when(bookService.getById(bookId)).thenReturn(book);

        String result = bookController.detail(bookId, model);

        assertNotNull(result);
        assertEquals("detail", result);

        verify(bookService, times(1)).getById(bookId);
        verify(model, times(1)).addAttribute("book", book);

        reset(bookService, model);

        when(bookService.getById(bookId)).thenReturn(null);

        result = bookController.detail(bookId, model);

        assertNotNull(result);
        assertEquals("detail", result);

        verify(bookService, times(1)).getById(bookId);
        verify(model, times(0)).addAttribute(anyString(), any());
    }
}

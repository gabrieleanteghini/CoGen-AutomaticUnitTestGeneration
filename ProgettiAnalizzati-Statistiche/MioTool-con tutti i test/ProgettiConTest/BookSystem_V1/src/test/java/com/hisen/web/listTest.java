package com.hisen.web;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.springframework.ui.Model;
import com.hisen.service.BookService;
import java.util.List;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class listTest {
  
  @InjectMocks
  BookController bookController;
  
  @Mock
  BookService bookServiceMock;
  
  @Mock
  Model modelMock;
  
  @BeforeEach
  void setUp() {
    MockitoAnnotations.openMocks(this);
  }
  
  @Test
  void testList() {
    List<Book> bookList = new ArrayList<>();
    // add test data to bookList
    
    when(bookServiceMock.getList(0, 10)).thenReturn(bookList);
    
    String result = bookController.list(modelMock);
    
    assertEquals("list", result);
    // add additional assertions for the behavior of your method
  }

  @Test
  void testList_withEmptyBookList() {
    List<Book> bookList = new ArrayList<>();
      
    when(bookServiceMock.getList(0, 10)).thenReturn(bookList);
    
    String result = bookController.list(modelMock);
    
    assertEquals("list", result);
    verify(modelMock).addAttribute("list", bookList);
  }

  @Test
  void testList_withNonEmptyBookList() {
    List<Book> bookList = new ArrayList<>();
    bookList.add(new Book("Title", "Author"));
    
    when(bookServiceMock.getList(0, 10)).thenReturn(bookList);
    
    String result = bookController.list(modelMock);
    
    assertEquals("list", result);
    verify(modelMock).addAttribute("list", bookList);
  }

  @Test
  void testList_withNullBookList() {
    when(bookServiceMock.getList(0, 10)).thenReturn(null);
    
    String result = bookController.list(modelMock);
    
    assertEquals("list", result);
    verify(modelMock).addAttribute("list", null);
  }
}

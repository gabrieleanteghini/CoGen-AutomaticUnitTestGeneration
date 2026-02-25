package com.hisen.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Before;
import org.junit.Test;

import com.hisen.entity.Book;

public class setNameTest{
        
    /** 
    @Test
        public void testSetName_NullName() {
            // Test when the name is null
            String name = null;
            Book book = new Book();
            assertThrows(IllegalArgumentException.class, () -> {
                book.setName(name);
            });
        }

        @Test
        public void testSetName_EmptyName() {
            // Test when the name is empty
            String name = "";
            Book book = new Book();
            assertThrows(IllegalArgumentException.class, () -> {
                book.setName(name);
            });
        }

        @Test
        public void testSetName_WhitespaceName() {
            // Test when the name is whitespace
            Book book = new Book();
            String name = "   ";
            assertThrows(IllegalArgumentException.class, () -> {
                book.setName(name);
            });
        }
        */

        @Test
        public void testSetName_ValidName() {
            // Test when the name is valid
            Book book = new Book();
            String name = "Java Programming";
            book.setName(name);
            assertEquals(name, book.getName());
        }

        @Test
        public void testSetName_MaxLengthName() {
            // Test when the name is at its maximum length
            Book book = new Book();
            String name = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Phasellus in lacus ultrices, elementum sem vel, finibus nulla.";
            book.setName(name);
            assertEquals(name, book.getName());
        }

        @Test
        public void testSetName_NameWithSpecialCharacters() {
            // Test when the name contains special characters
            String name = "Java & Python";
            Book book = new Book();
            book.setName(name);
            assertEquals(name, book.getName());
        }

        @Test
        public void testSetName_NameWithNumbers() {
            // Test when the name contains numbers
            String name = "Programming 101";
            Book book = new Book();
            book.setName(name);
            assertEquals(name, book.getName());
        }
    }
    // Generated code

    // your code
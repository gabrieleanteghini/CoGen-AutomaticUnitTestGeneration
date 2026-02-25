package de.daslaboratorium.machinelearning.classifier;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

public class setMemoryCapacityTest {

    private YourClassName yourClass;

    @BeforeEach
    public void setUp() {
        yourClass = new YourClassName();
        // Add any necessary setup steps here
    }

    @Test
    public void testSetMemoryCapacity() {
        int memoryCapacity = 10;
        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());

        memoryCapacity = 0;
        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());

        memoryCapacity = 5;
        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());

        memoryCapacity = 10;
        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());

        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());

        memoryCapacity = -5;
        assertThrows(IllegalArgumentException.class, () -> {
            yourClass.setMemoryCapacity(memoryCapacity);
        });

        memoryCapacity = 15;
        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());

        memoryCapacity = 7;
        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());

        memoryCapacity = 10;
        yourClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, yourClass.getMemoryCapacity());
    }
}

package de.daslaboratorium.machinelearning.classifier;

import org.junit.Before;
import org.junit.Test;

public class getMemoryCapacityTest {

    @Test
    public void testGetMemoryCapacity() {
        MyClass myClass = new MyClass();
        assertEquals(0, myClass.getMemoryCapacity());
    }

    @Test
    public void testGetMemoryCapacityGreaterThanZero() {
        MyClass myClass = new MyClass();
        int memoryCapacity = 16; // specify the desired memory capacity value
        myClass.setMemoryCapacity(memoryCapacity);
        assertEquals(memoryCapacity, myClass.getMemoryCapacity());
    }
}

package com.dainavi.learning.java;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    Main main = new Main();

    @Test
    void shouldReturnHelloWorld() {

        String result = main.hello();

        assertEquals("Hello World", result);
    }

    @Test
    void shouldReturnSum(){
        int result = main.add(5,6);
        assertEquals(11, result);
    }

    @Test
    void shouldReturnDifference(){
        int result = main.subtract(17, 7);
        assertEquals(10, result);
    }
}
package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test
    public void testGreet() {
        assertEquals("Hello, DevOps CI!", App.greet("DevOps CI"));
    }

    @Test
    public void testGreetNotNull() {
        assertNotNull(App.greet("world"));
    }
}

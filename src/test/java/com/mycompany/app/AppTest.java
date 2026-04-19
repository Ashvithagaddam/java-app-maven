package com.mycompany.app;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit test for simple App.
 */
class AppTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    /**
     * Sets up the test environment by redirecting the System.out stream
     * to a ByteArrayOutputStream so we can capture the console output.
     */
    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    /**
     * Restores the original System.out stream after each test is finished.
     */
    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    /**
     * Test to verify that the App's main method prints "Hello World!" to the console.
     */
    @Test
    void shouldPrintHelloWorld() {
        App.main(new String[]{});
        assertEquals("Hello World!" + System.lineSeparator(), outContent.toString());
    }
}

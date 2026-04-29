package com.chargepoint.gameoflife.renderer;

import com.chargepoint.gameoflife.model.CellState;
import com.chargepoint.gameoflife.model.Universe;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleRendererTest {

    private ConsoleRenderer renderer;
    private ByteArrayOutputStream outputCapture;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        renderer = new ConsoleRenderer();
        outputCapture = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputCapture));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void renderOutputContainsGenerationNumber() {
        Universe universe = new Universe(3, 3);
        renderer.render(universe, 5);

        assertTrue(outputCapture.toString().contains("5"));
    }

    @Test
    void renderOutputContainsAliveCellSymbol() {
        Universe universe = new Universe(3, 3);
        universe.set(1, 1, CellState.ALIVE);
        renderer.render(universe, 0);

        assertTrue(outputCapture.toString().contains("*"));
    }

    @Test
    void renderOutputContainsDeadCellSymbol() {
        Universe universe = new Universe(3, 3);
        renderer.render(universe, 0);

        assertTrue(outputCapture.toString().contains("."));
    }

    @Test
    void renderAllDeadUniverseContainsNoAliveCellSymbol() {
        Universe universe = new Universe(3, 3);
        renderer.render(universe, 0);

        assertTrue(!outputCapture.toString().contains("*"));
    }

    @Test
    void renderOutputRowCountMatchesUniverseRows() {
        Universe universe = new Universe(4, 4);
        renderer.render(universe, 0);

        String output = outputCapture.toString();
        long newlineCount = output.chars().filter(c -> c == '\n').count();
        // header lines + 4 grid rows + blank line
        assertTrue(newlineCount >= 4);
    }
}

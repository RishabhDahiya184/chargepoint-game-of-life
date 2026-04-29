package com.chargepoint.gameoflife.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UniverseTest {

    @Test
    void newUniverseHasCorrectDimensions() {
        Universe universe = new Universe(10, 15);
        assertEquals(10, universe.getRows());
        assertEquals(15, universe.getCols());
    }

    @Test
    void allCellsAreDeadOnCreation() {
        Universe universe = new Universe(5, 5);
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                assertEquals(CellState.DEAD, universe.get(r, c));
            }
        }
    }

    @Test
    void setAndGetCellState() {
        Universe universe = new Universe(5, 5);
        universe.set(2, 3, CellState.ALIVE);
        assertEquals(CellState.ALIVE, universe.get(2, 3));
    }

    @Test
    void setCellToDeadAfterAlive() {
        Universe universe = new Universe(5, 5);
        universe.set(1, 1, CellState.ALIVE);
        universe.set(1, 1, CellState.DEAD);
        assertEquals(CellState.DEAD, universe.get(1, 1));
    }

    @Test
    void getOutOfBoundsNegativeRowReturnsDead() {
        Universe universe = new Universe(5, 5);
        assertEquals(CellState.DEAD, universe.get(-1, 2));
    }

    @Test
    void getOutOfBoundsNegativeColReturnsDead() {
        Universe universe = new Universe(5, 5);
        assertEquals(CellState.DEAD, universe.get(2, -1));
    }

    @Test
    void getOutOfBoundsOverRowReturnsDead() {
        Universe universe = new Universe(5, 5);
        assertEquals(CellState.DEAD, universe.get(5, 2));
    }

    @Test
    void getOutOfBoundsOverColReturnsDead() {
        Universe universe = new Universe(5, 5);
        assertEquals(CellState.DEAD, universe.get(2, 5));
    }

    @Test
    void setOutOfBoundsDoesNotThrow() {
        Universe universe = new Universe(5, 5);
        assertDoesNotThrow(() -> universe.set(-1, 0, CellState.ALIVE));
        assertDoesNotThrow(() -> universe.set(0, -1, CellState.ALIVE));
        assertDoesNotThrow(() -> universe.set(10, 0, CellState.ALIVE));
        assertDoesNotThrow(() -> universe.set(0, 10, CellState.ALIVE));
    }
}

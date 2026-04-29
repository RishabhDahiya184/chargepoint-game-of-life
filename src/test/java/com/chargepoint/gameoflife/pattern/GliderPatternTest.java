package com.chargepoint.gameoflife.pattern;

import com.chargepoint.gameoflife.model.CellState;
import com.chargepoint.gameoflife.model.Universe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GliderPatternTest {

    private GliderPattern gliderPattern;

    @BeforeEach
    void setUp() {
        gliderPattern = new GliderPattern();
    }

    @Test
    void gliderActivatesExactlyFiveCells() {
        Universe universe = new Universe(11, 11);
        gliderPattern.apply(universe);

        int aliveCells = 0;
        for (int r = 0; r < universe.getRows(); r++) {
            for (int c = 0; c < universe.getCols(); c++) {
                if (universe.get(r, c) == CellState.ALIVE) {
                    aliveCells++;
                }
            }
        }

        assertEquals(5, aliveCells);
    }

    @Test
    void gliderCellsArePlacedAtExpectedPositions() {
        Universe universe = new Universe(11, 11);
        gliderPattern.apply(universe);

        int row = universe.getRows() / 2;
        int col = universe.getCols() / 2;

        assertEquals(CellState.ALIVE, universe.get(row,     col + 1));
        assertEquals(CellState.ALIVE, universe.get(row + 1, col + 2));
        assertEquals(CellState.ALIVE, universe.get(row + 2, col));
        assertEquals(CellState.ALIVE, universe.get(row + 2, col + 1));
        assertEquals(CellState.ALIVE, universe.get(row + 2, col + 2));
    }

    @Test
    void gliderDoesNotActivateCellsOutsidePattern() {
        Universe universe = new Universe(11, 11);
        gliderPattern.apply(universe);

        int row = universe.getRows() / 2;
        int col = universe.getCols() / 2;

        assertEquals(CellState.DEAD, universe.get(row,     col));
        assertEquals(CellState.DEAD, universe.get(row,     col + 2));
        assertEquals(CellState.DEAD, universe.get(row + 1, col));
        assertEquals(CellState.DEAD, universe.get(row + 1, col + 1));
    }

    @Test
    void applyOnAlreadyAliveUniverseOnlySetsPatternCells() {
        Universe universe = new Universe(11, 11);
        universe.set(0, 0, CellState.ALIVE);
        gliderPattern.apply(universe);

        assertEquals(CellState.ALIVE, universe.get(0, 0));
    }
}

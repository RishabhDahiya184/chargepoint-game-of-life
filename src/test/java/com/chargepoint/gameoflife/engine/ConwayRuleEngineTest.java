package com.chargepoint.gameoflife.engine;

import com.chargepoint.gameoflife.engine.impl.ConwayRuleEngine;
import com.chargepoint.gameoflife.model.CellState;
import com.chargepoint.gameoflife.model.Universe;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConwayRuleEngineTest {

    private ConwayRuleEngine ruleEngine;

    @BeforeEach
    void setUp() {
        ruleEngine = new ConwayRuleEngine();
    }

    // --- Underpopulation ---

    @Test
    void liveCellWithNoNeighboursDies() {
        Universe universe = new Universe(5, 5);
        universe.set(2, 2, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.DEAD, next.get(2, 2));
    }

    @Test
    void liveCellWithOneNeighbourDies() {
        Universe universe = new Universe(5, 5);
        universe.set(2, 2, CellState.ALIVE);
        universe.set(2, 3, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.DEAD, next.get(2, 2));
        assertEquals(CellState.DEAD, next.get(2, 3));
    }

    // --- Survival ---

    @Test
    void liveCellWithTwoNeighboursSurvives() {
        Universe universe = new Universe(5, 5);
        universe.set(2, 2, CellState.ALIVE);
        universe.set(2, 1, CellState.ALIVE);
        universe.set(2, 3, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.ALIVE, next.get(2, 2));
    }

    @Test
    void liveCellWithThreeNeighboursSurvives() {
        Universe universe = new Universe(5, 5);
        universe.set(2, 2, CellState.ALIVE);
        universe.set(1, 1, CellState.ALIVE);
        universe.set(1, 2, CellState.ALIVE);
        universe.set(1, 3, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.ALIVE, next.get(2, 2));
    }

    // --- Overpopulation ---

    @Test
    void liveCellWithFourNeighboursDies() {
        Universe universe = new Universe(5, 5);
        universe.set(2, 2, CellState.ALIVE);
        universe.set(1, 1, CellState.ALIVE);
        universe.set(1, 2, CellState.ALIVE);
        universe.set(1, 3, CellState.ALIVE);
        universe.set(2, 1, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.DEAD, next.get(2, 2));
    }

    @Test
    void liveCellWithEightNeighboursDies() {
        Universe universe = new Universe(5, 5);
        for (int r = 1; r <= 3; r++) {
            for (int c = 1; c <= 3; c++) {
                universe.set(r, c, CellState.ALIVE);
            }
        }

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.DEAD, next.get(2, 2));
    }

    // --- Reproduction ---

    @Test
    void deadCellWithExactlyThreeNeighboursBecomesAlive() {
        Universe universe = new Universe(5, 5);
        universe.set(1, 2, CellState.ALIVE);
        universe.set(2, 1, CellState.ALIVE);
        universe.set(2, 3, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.ALIVE, next.get(2, 2));
    }

    @Test
    void deadCellWithTwoNeighboursStaysDead() {
        Universe universe = new Universe(5, 5);
        universe.set(1, 2, CellState.ALIVE);
        universe.set(2, 1, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.DEAD, next.get(2, 2));
    }

    @Test
    void deadCellWithFourNeighboursStaysDead() {
        Universe universe = new Universe(5, 5);
        universe.set(1, 1, CellState.ALIVE);
        universe.set(1, 2, CellState.ALIVE);
        universe.set(1, 3, CellState.ALIVE);
        universe.set(2, 1, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.DEAD, next.get(2, 2));
    }

    // --- Edge cases ---

    @Test
    void allDeadUniverseRemainsAllDead() {
        Universe universe = new Universe(5, 5);

        Universe next = ruleEngine.nextGeneration(universe);

        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                assertEquals(CellState.DEAD, next.get(r, c));
            }
        }
    }

    @Test
    void nextGenerationPreservesGridDimensions() {
        Universe universe = new Universe(8, 12);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(8, next.getRows());
        assertEquals(12, next.getCols());
    }

    @Test
    void nextGenerationDoesNotMutateCurrentUniverse() {
        Universe universe = new Universe(5, 5);
        universe.set(2, 2, CellState.ALIVE);

        ruleEngine.nextGeneration(universe);

        assertEquals(CellState.ALIVE, universe.get(2, 2));
    }

    @Test
    void blinkerOscillatesCorrectly() {
        // Blinker: horizontal line of 3
        //   . . . . .
        //   . * * * .
        //   . . . . .
        // After one tick becomes a vertical line
        Universe universe = new Universe(5, 5);
        universe.set(2, 1, CellState.ALIVE);
        universe.set(2, 2, CellState.ALIVE);
        universe.set(2, 3, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.DEAD,  next.get(2, 1));
        assertEquals(CellState.ALIVE, next.get(1, 2));
        assertEquals(CellState.ALIVE, next.get(2, 2));
        assertEquals(CellState.ALIVE, next.get(3, 2));
        assertEquals(CellState.DEAD,  next.get(2, 3));
    }

    @Test
    void blockStillLifeRemainsUnchanged() {
        // 2x2 block is a still life
        Universe universe = new Universe(6, 6);
        universe.set(2, 2, CellState.ALIVE);
        universe.set(2, 3, CellState.ALIVE);
        universe.set(3, 2, CellState.ALIVE);
        universe.set(3, 3, CellState.ALIVE);

        Universe next = ruleEngine.nextGeneration(universe);

        assertEquals(CellState.ALIVE, next.get(2, 2));
        assertEquals(CellState.ALIVE, next.get(2, 3));
        assertEquals(CellState.ALIVE, next.get(3, 2));
        assertEquals(CellState.ALIVE, next.get(3, 3));
    }
}

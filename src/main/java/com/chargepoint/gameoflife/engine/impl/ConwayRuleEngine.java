package com.chargepoint.gameoflife.engine.impl;

import com.chargepoint.gameoflife.engine.RuleEngine;
import com.chargepoint.gameoflife.model.CellState;
import com.chargepoint.gameoflife.model.Universe;
import org.springframework.stereotype.Component;

@Component
public class ConwayRuleEngine implements RuleEngine {

    @Override
    public Universe nextGeneration(Universe current) {

        Universe next = new Universe(current.getRows(), current.getCols());

        for (int row = 0; row < current.getRows(); row++) {
            for (int col = 0; col < current.getCols(); col++) {

                int aliveNeighbours = countAliveNeighbours(current, row, col);
                CellState currentState = current.get(row, col);

                if (currentState == CellState.ALIVE) {

                    if (aliveNeighbours == 2 || aliveNeighbours == 3) {
                        next.set(row, col, CellState.ALIVE);
                    } else {
                        next.set(row, col, CellState.DEAD);
                    }

                } else {

                    if (aliveNeighbours == 3) {
                        next.set(row, col, CellState.ALIVE);
                    } else {
                        next.set(row, col, CellState.DEAD);
                    }
                }
            }
        }

        return next;
    }

    private int countAliveNeighbours(Universe universe, int row, int col) {

        int count = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                if (i == 0 && j == 0) continue;

                if (universe.get(row + i, col + j) == CellState.ALIVE) {
                    count++;
                }
            }
        }

        return count;
    }
}
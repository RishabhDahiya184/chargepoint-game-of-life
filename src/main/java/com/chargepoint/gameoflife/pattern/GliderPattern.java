package com.chargepoint.gameoflife.pattern;

import com.chargepoint.gameoflife.model.CellState;
import com.chargepoint.gameoflife.model.Universe;
import org.springframework.stereotype.Component;

@Component
public class GliderPattern {

    public void apply(Universe universe) {

        int row = universe.getRows() / 2;
        int col = universe.getCols() / 2;

        universe.set(row, col + 1, CellState.ALIVE);
        universe.set(row + 1, col + 2, CellState.ALIVE);
        universe.set(row + 2, col, CellState.ALIVE);
        universe.set(row + 2, col + 1, CellState.ALIVE);
        universe.set(row + 2, col + 2, CellState.ALIVE);
    }
}
package com.chargepoint.gameoflife.renderer;

import com.chargepoint.gameoflife.model.CellState;
import com.chargepoint.gameoflife.model.Universe;
import org.springframework.stereotype.Component;

@Component
public class ConsoleRenderer {

    public void render(Universe universe, int generation) {

        System.out.println();
        System.out.println("Generation : " + generation);
        System.out.println("--------------------------------");

        for (int row = 0; row < universe.getRows(); row++) {

            for (int col = 0; col < universe.getCols(); col++) {

                if (universe.get(row, col) == CellState.ALIVE) {
                    System.out.print("* ");
                } else {
                    System.out.print(". ");
                }
            }

            System.out.println();
        }
    }
}
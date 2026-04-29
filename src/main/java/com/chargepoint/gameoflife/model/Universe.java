package com.chargepoint.gameoflife.model;

public class Universe {

    private final int rows;
    private final int cols;
    private final CellState[][] grid;

    public Universe(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new CellState[rows][cols];

        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                grid[i][j] = CellState.DEAD;
    }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public CellState get(int r, int c) {
        if (r < 0 || c < 0 || r >= rows || c >= cols) {
            return CellState.DEAD;
        }
        return grid[r][c];
    }

    public void set(int r, int c, CellState state) {
        if (r >= 0 && c >= 0 && r < rows && c < cols) {
            grid[r][c] = state;
        }
    }
}
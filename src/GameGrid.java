public class GameGrid {
    /**
     * A grid that a game piece moves on. Each element indicates the
     * direction the game piece should move next (either "NE", "NW",
     * "SE", or "SW").
     */
    private String[][] grid;

    // CONSTRUCTOR NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    public GameGrid(String[][] g) {
        grid = g;
    }

    // METHOD NOT IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    public String[][] getGrid() {
        return grid;
    }

    /**
     * Computes and returns the number of moves that are taken
     * by the game piece when following a path through the grid
     * Preconditions: startRow is a valid row index.
     *                startCol is a valid column index.
     *                There exists a path that moves the game piece
     *                from the starting position to past the
     *                boundaries of the grid.
     * Postcondition: grid is unchanged.
     */
    public int navigate(int startRow, int startCol) {
        int move = 0;
        int row = startRow;
        int col = startCol;
        while (row < grid.length && col < grid[0].length && row >= 0 && col >= 0) {
            String dir = grid[row][col];
            if (dir.equals("NE")) {
                row--;
                col++;
            } else if (dir.equals("NW")) {
                row--;
                col--;
            } else if (dir.equals("SE")) {
                row++;
                col++;
            } else if (dir.equals("SW")) {
                row++;
                col--;
            }
            move++;
        }
        return move;
    }
}
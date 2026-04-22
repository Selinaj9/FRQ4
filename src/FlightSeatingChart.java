public class FlightSeatingChart {

    /** 2D array containing all passengers on a flight */
    private Passenger[][] chart;

    // CONSTRUCTOR NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    public FlightSeatingChart(Passenger[][] c) {
        chart = c;
    }

    // METHOD NOT IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    public Passenger[][] getChart() {
        return chart;
    }

    /**
     * Moves the passenger with the highest loyalty rating seated in
     * a row greater than upgradeRow to chart[upgradeRow][upgradeCol]
     * Preconditions: upgradeRow and upgradeCol are valid row and
     * column indices, respectively, in chart.
     * chart[upgradeRow][upgradeCol] is null.
     * There is at least one passenger in a row
     * greater than upgradeRow.
     */
    public void upgrade(int upgradeRow, int upgradeCol) {
        int max = 0;
        int row = 0;
        int col = 0;
        for (int r = upgradeRow + 1; r < chart.length; r++) {
            for (int c = 0; c < chart[0].length; c++) {
                if (chart[r][c] != null) {
                    int rating = chart[r][c].getRating();
                    if (rating > max) {
                        max = rating;
                        row = r;
                        col = c;
                    }
                }
            }
        }
        chart[upgradeRow][upgradeCol] = chart[row][col];
        chart[row][col] = null;
    }
}
public class Schedule {

    private Appointment[][] sched;

    // CONSTRUCTOR NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    public Schedule(Appointment[][] s) {
        sched = s;
    }

    /**
     * Returns the index of a column containing the fewest
     * occurrences of the status indicated by the parameter
     * target
     * Preconditions: sched is not null and no elements
     *                of sched are null.
     *                sched has at least one row and at
     *                least one column.
     */
    public int columnWithFewest(String target) {
        int min = sched.length;
        int col = 0;
        for (int c = 0; c < sched[0].length; c++) {
            int count = 0;
            for (int r = 0; r < sched.length; r++) {
                if (sched[r][c].getStatus().equals(target)) {
                    count++;
                }
            }
            if (count < min) {
                min = count;
                col = c;
            }
        }
        return col;
    }
}
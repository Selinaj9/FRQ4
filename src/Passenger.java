public class Passenger {

    // INSTANCE VARIABLES NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    private int rating;
    private String ID;

    // CONSTRUCTOR NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    public Passenger(int r, String id) {
        rating = r;
        ID = id;
    }

    // METHOD IMPLEMENTATIONS NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    /**
     * Returns the loyalty rating of the passenger,
     * guaranteed to be positive
     */
    public int getRating() {
        return rating;
    }

    /**
     * Returns the passenger's unique ID
     */
    public String getID() {
        return ID;
    }
}
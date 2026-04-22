public class Appointment {
    // INSTANCE VARIABLES NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    private String status;
    private int roomNumber;

    // CONSTRUCTOR NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    public Appointment(String s, int r) {
        status = s;
        roomNumber = r;
    }

    // METHOD IMPLEMENTATIONS NOT SHOWN IN ORIGINAL FRQ;
    // PROVIDED HERE FOR TESTING
    /**
     * Returns the status of the appointment ("free", "busy", etc.)
     */
    public String getStatus() {
        return status;
    }

    /**
     * Returns the room number of the appointment location
     */
    public int getRoomNumber() {
        return roomNumber;
    }
}
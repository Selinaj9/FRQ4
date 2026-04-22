public class FlightTester {
    public static void main(String[] args) {
        Passenger p00 = new Passenger(72, "sk982");
        Passenger p01 = new Passenger(619, "hg992");
        Passenger p02 = new Passenger(45, "ls011");
        Passenger p03 = new Passenger(504, "dh837");
        Passenger p10 = new Passenger(613, "hf733");
        Passenger p12 = new Passenger(56, "ix873");
        Passenger p14 = new Passenger(48, "dk984");
        Passenger p20 = new Passenger(208, "cl984");
        Passenger p23 = new Passenger(405, "tt423");
        Passenger p30 = new Passenger(175, "fs743");
        Passenger p31 = new Passenger(180, "cm408");
        Passenger p33 = new Passenger(607, "mo002");
        Passenger p34 = new Passenger(202, "ic676");
        Passenger p42 = new Passenger(177, "sm058");
        Passenger p43 = new Passenger(128, "dl995");
        Passenger p44 = new Passenger(184, "rc090");
        Passenger p50 = new Passenger(199, "ar522");
        Passenger p51 = new Passenger(354, "cr321");
        Passenger p52 = new Passenger(98, "pt108");
        Passenger p54 = new Passenger(213, "rf999");

        Passenger[][] seating = {
                {p00, p01, p02, p03, null},
                {p10, null, p12, null, p14},
                {p20, null, null, p23, null},
                {p30, p31, null, p33, p34},
                {null, null, p42, p43, p44},
                {p50, p51, p52, null, p54}
        };

        FlightSeatingChart flight = new FlightSeatingChart(seating);

        System.out.println("Running TEST 1...");
        flight.upgrade(1, 3);
        Passenger[][] seatingAfterUpgrades = {
                {p00, p01, p02, p03, null},
                {p10, null, p12, p33, p14},
                {p20, null, null, p23, null},
                {p30, p31, null, null, p34},
                {null, null, p42, p43, p44},
                {p50, p51, p52, null, p54}
        };
        boolean testPassed = true;
        for (int r = 0; r < seating.length; r++) {
            for (int c = 0; c < seating[0].length; c++) {
                if (seating[r][c] != seatingAfterUpgrades[r][c]) {
                    testPassed = false;
                    System.out.println("-- incorrect value after update(1, 3): row = " + r + ", col = " + c);
                }
            }
        }
        if (testPassed) {
            System.out.println("TEST 1 PASSED!");
        } else {
            System.out.println("!!!!!! TEST 1 FAILED !!!!!!");
        }

        System.out.println("\nRunning TEST 2...");
        flight.upgrade(4, 0);
        Passenger[][] seatingAfterUpgrades2 = {
                {p00, p01, p02, p03, null},
                {p10, null, p12, p33, p14},
                {p20, null, null, p23, null},
                {p30, p31, null, null, p34},
                {p51, null, p42, p43, p44},
                {p50, null, p52, null, p54}
        };
        testPassed = true;
        for (int r = 0; r < seating.length; r++) {
            for (int c = 0; c < seating[0].length; c++) {
                if (seating[r][c] != seatingAfterUpgrades2[r][c]) {
                    testPassed = false;
                    System.out.println("-- incorrect value after update(4, 0): row = " + r + ", col = " + c);
                }
            }
        }
        if (testPassed) {
            System.out.println("TEST 2 PASSED!");
        } else {
            System.out.println("!!!!!! TEST 2 FAILED !!!!!!");
        }

        System.out.println("\nRunning TEST 3...");
        flight.upgrade(0, 4);
        Passenger[][] seatingAfterUpgrades3 = {
                {p00, p01, p02, p03, p10},
                {null, null, p12, p33, p14},
                {p20, null, null, p23, null},
                {p30, p31, null, null, p34},
                {p51, null, p42, p43, p44},
                {p50, null, p52, null, p54}
        };
        testPassed = true;
        for (int r = 0; r < seating.length; r++) {
            for (int c = 0; c < seating[0].length; c++) {
                if (seating[r][c] != seatingAfterUpgrades3[r][c]) {
                    testPassed = false;
                    System.out.println("-- incorrect value after update(0, 4): row = " + r + ", col = " + c);
                }
            }
        }
        if (testPassed) {
            System.out.println("TEST 3 PASSED!");
        } else {
            System.out.println("!!!!!! TEST 3 FAILED !!!!!!");
        }
    }
}
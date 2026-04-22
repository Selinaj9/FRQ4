public class ScheduleTester {
    public static void main(String[] args) {
        Appointment apt00 = new Appointment("free", 100);
        Appointment apt01 = new Appointment("free", 100);
        Appointment apt02 = new Appointment("free", 100);
        Appointment apt03 = new Appointment("busy", 206);
        Appointment apt04 = new Appointment("busy", 204);
        Appointment apt10 = new Appointment("free", 100);
        Appointment apt11 = new Appointment("free", 100);
        Appointment apt12 = new Appointment("busy", 304);
        Appointment apt13 = new Appointment("busy", 206);
        Appointment apt14 = new Appointment("busy", 202);
        Appointment apt20 = new Appointment("hold", 201);
        Appointment apt21 = new Appointment("busy", 105);
        Appointment apt22 = new Appointment("busy", 205);
        Appointment apt23 = new Appointment("free", 100);
        Appointment apt24 = new Appointment("busy", 205);
        Appointment apt30 = new Appointment("busy", 204);
        Appointment apt31 = new Appointment("free", 100);
        Appointment apt32 = new Appointment("busy", 310);
        Appointment apt33 = new Appointment("hold", 110);
        Appointment apt34 = new Appointment("free", 100);
        Appointment apt40 = new Appointment("busy", 204);
        Appointment apt41 = new Appointment("hold", 201);
        Appointment apt42 = new Appointment("hold", 310);
        Appointment apt43 = new Appointment("busy", 105);
        Appointment apt44 = new Appointment("free", 100);
        Appointment apt50 = new Appointment("busy", 105);
        Appointment apt51 = new Appointment("busy", 208);
        Appointment apt52 = new Appointment("hold", 310);
        Appointment apt53 = new Appointment("busy", 105);
        Appointment apt54 = new Appointment("free", 100);

        Appointment[][] appointments = {
                {apt00, apt01, apt02, apt03, apt04},
                {apt10, apt11, apt12, apt13, apt14},
                {apt20, apt21, apt22, apt23, apt24},
                {apt30, apt31, apt32, apt33, apt34},
                {apt40, apt41, apt42, apt43, apt44},
                {apt50, apt51, apt52, apt53, apt54}
        };

        Schedule schedule = new Schedule(appointments);
        int fewest = schedule.columnWithFewest("busy");
        if (fewest == 1) {
            System.out.println("TEST 1 PASSES");
        } else {
            System.out.println("!!!!!! TEST 1 FAILS: columnWithFewest(\"busy\") should return 1, your method returns " + fewest);
        }
        fewest = schedule.columnWithFewest("free");
        if (fewest == 2 || fewest == 3) {
            System.out.println("TEST 2 PASSES");
        } else {
            System.out.println("!!!!!! TEST 2 FAILS: columnWithFewest(\"free\") should return 2 or 3, your method returns " + fewest);
        }
        fewest = schedule.columnWithFewest("hold");
        if (fewest == 4) {
            System.out.println("TEST 3 PASSES");
        } else {
            System.out.println("!!!!!! TEST 3 FAILS: columnWithFewest(\"hold\") should return 4, your method returns " + fewest);
        }

        Appointment[][] appointments2 = {
                {apt03, apt00, apt00},
                {apt00, apt00, apt00},
                {apt00, apt00, apt00},
                {apt00, apt00, apt00}
        };
        Schedule schedule2 = new Schedule(appointments2);
        int fewest2 = schedule2.columnWithFewest("free");
        if (fewest2 == 0) {
            System.out.println("TEST 4 PASSES");
        } else {
            System.out.println("!!!!!! TEST 4 FAILS: columnWithFewest(\"free\") should return 0, your method returns " + fewest2);
        }

        Appointment[][] appointments3 = {
                {apt00, apt00, apt03},
                {apt00, apt00, apt00},
                {apt00, apt00, apt00},
                {apt00, apt00, apt00}
        };

        Schedule schedule3 = new Schedule(appointments3);
        int fewest3 = schedule3.columnWithFewest("free");
        if (fewest3 == 2) {
            System.out.println("TEST 5 PASSES");
        } else {
            System.out.println("!!!!!! TEST 5 FAILS: columnWithFewest(\"free\") should return 2, your method returns " + fewest3);
        }

        Appointment[][] appointments4 = {
                {apt00, apt00, apt00},
                {apt00, apt00, apt00},
                {apt00, apt00, apt00},
                {apt03, apt00, apt00}
        };

        Schedule schedule4 = new Schedule(appointments4);
        int fewest4 = schedule4.columnWithFewest("free");
        if (fewest4 == 0) {
            System.out.println("TEST 6 PASSES");
        } else {
            System.out.println("!!!!!! TEST 6 FAILS: columnWithFewest(\"free\") should return 0, your method returns " + fewest4);
        }

        Appointment[][] appointments5 = {
                {apt00, apt00, apt00},
                {apt00, apt00, apt00},
                {apt00, apt00, apt00},
                {apt00, apt00, apt03}
        };

        Schedule schedule5 = new Schedule(appointments5);
        int fewest5 = schedule5.columnWithFewest("free");
        if (fewest5 == 2) {
            System.out.println("TEST 7 PASSES");
        } else {
            System.out.println("!!!!!! TEST 7 FAILS: columnWithFewest(\"free\") should return 2, your method returns " + fewest5);
        }

        Appointment[][] appointments6 = {
                {apt00, apt00, apt00},
                {apt00, apt00, apt00},
                {apt00, apt03, apt00},
                {apt00, apt00, apt00}
        };

        Schedule schedule6 = new Schedule(appointments6);
        int fewest6 = schedule6.columnWithFewest("free");
        if (fewest6 == 1) {
            System.out.println("TEST 8 PASSES");
        } else {
            System.out.println("!!!!!! TEST 8 FAILS: columnWithFewest(\"free\") should return 1, your method returns " + fewest6);
        }
    }
}
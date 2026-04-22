public class GameGridTester {
    public static void main(String[] args) {
        String[][] testGrid = {
                {"SE", "SE", "NE", "NW", "NW", "SW", "SE"},
                {"NE", "SE", "NE", "SE", "NE", "SE", "NE"},
                {"NW", "NW", "NE", "NW", "SE", "SW", "SE"},
                {"SE", "SW", "SE", "SW", "NE", "SW", "NW"},
                {"SW", "NE", "NW", "NE", "SE", "NE", "SW"}
        };

        GameGrid game = new GameGrid(testGrid);
        int test = game.navigate(0, 0);
        if (test == 7) {
            System.out.println("TEST 1 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 1 FAILED !!!! should return 7, yours returns " + test);
        }
        test = game.navigate(0, 1);
        if (test == 3) {
            System.out.println("TEST 2 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 2 FAILED !!!! should return 3, yours returns " + test);
        }
        test = game.navigate(0, 2);
        if (test == 1) {
            System.out.println("TEST 3 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 3 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(0, 3);
        if (test == 1) {
            System.out.println("TEST 4 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 4 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(0, 4);
        if (test == 1) {
            System.out.println("TEST 5 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 5 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(0, 6);
        if (test == 1) {
            System.out.println("TEST 6 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 6 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(1, 0);
        if (test == 4) {
            System.out.println("TEST 7 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 7 FAILED !!!! should return 4, yours returns " + test);
        }
        test = game.navigate(1, 1);
        if (test == 6) {
            System.out.println("TEST 8 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 8 FAILED !!!! should return 6, yours returns " + test);
        }
        test = game.navigate(1, 2);
        if (test == 2) {
            System.out.println("TEST 9 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 9 FAILED !!!! should return 2, yours returns " + test);
        }
        test = game.navigate(1, 3);
        if (test == 4) {
            System.out.println("TEST 10 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 10 FAILED !!!! should return 4, yours returns " + test);
        }
        test = game.navigate(1, 5);
        if (test == 2) {
            System.out.println("TEST 11 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 11 FAILED !!!! should return 2, yours returns " + test);
        }
        test = game.navigate(1, 6);
        if (test == 1) {
            System.out.println("TEST 12 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 12 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(2, 0);
        if (test == 1) {
            System.out.println("TEST 13 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 13 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(2, 1);
        if (test == 5) {
            System.out.println("TEST 14 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 14 FAILED !!!! should return 5, yours returns " + test);
        }
        test = game.navigate(3, 5);
        if (test == 2) {
            System.out.println("TEST 15 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 15 FAILED !!!! should return 2, yours returns " + test);
        }
        test = game.navigate(4, 0);
        if (test == 1) {
            System.out.println("TEST 16 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 16 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(4, 2);
        if (test == 3) {
            System.out.println("TEST 17 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 17 FAILED !!!! should return 3, yours returns " + test);
        }
        test = game.navigate(4, 4);
        if (test == 1) {
            System.out.println("TEST 18 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 18 FAILED !!!! should return 1, yours returns " + test);
        }
        test = game.navigate(4, 6);
        if (test == 1) {
            System.out.println("TEST 19 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 19 FAILED !!!! should return 1, yours returns " + test);
        }

        String[][] origGrid = {
                {"SE", "SE", "NE", "NW", "NW", "SW", "SE"},
                {"NE", "SE", "NE", "SE", "NE", "SE", "NE"},
                {"NW", "NW", "NE", "NW", "SE", "SW", "SE"},
                {"SE", "SW", "SE", "SW", "NE", "SW", "NW"},
                {"SW", "NE", "NW", "NE", "SE", "NE", "SW"}
        };

        boolean test20passed = true;
        String[][] compareGrid = game.getGrid();
        for (int r = 0; r < origGrid.length; r++) {
            for (int c = 0; c < origGrid[0].length; c++) {
                if (!compareGrid[r][c].equals(origGrid[r][c])) {
                    test20passed = false;
                    break;
                }
            }
        }
        if (test20passed) {
            System.out.println("TEST 20 PASSED!");
        } else {
            System.out.println("!!!!!!! TEST 20 FAILED !!!! Your method modifies grid which violates its postcondition!");
        }
    }
}
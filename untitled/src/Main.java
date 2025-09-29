public class Main {
    public static void main(String[] args) {

        String[] cities = {"JHB", "DBN", "CTN", "PE"};
        String[][] speed = {
                {"128km", "135km", "139km"},
                {"155km", "129km", "175km"},
                {"129km", "130km", "185km"},
                {"195km", "155km", "221km"}
        };
        int[][] speedingFines = {
                {128, 135, 139},
                {155, 129, 175},
                {129, 130, 185},
                {195, 155, 221}

        };
        System.out.println("***************************************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("****************************************************");
        System.out.printf("%16s%13s%12s\n", "JAN", "FEB", "MAR");

        for (int i = 0; i < cities.length; i++) {
            System.out.printf("%3s%14s%13s%13s\n", cities[i], speed[i][0], speed[i][1], speed[i][2]);

        }
        System.out.println("****************************************************");
        System.out.println("SPEEDING FINES STATISTICS ");
        System.out.println("****************************************************");

        //declaration of min and max, they are the place-holders/temp
        int max = speedingFines[0][0];
        int min = speedingFines[0][0];

        for (int i = 0; i < cities.length; i++) {
            //the  [i] makes the index arrays one
            for (int j = 0; j < speedingFines[i].length; j++) {


                if (speedingFines[i][j] > max) {
                    max = speedingFines[i][j];
                }
                if (speedingFines[i][j] < min) {
                    min = speedingFines[i][j];

                }

            }
        }
            System.out.println("Maximum speed captured: " + max+"km");
            System.out.println("Minimum speed captured: " + min+"km");



    }

}







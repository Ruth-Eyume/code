//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String []vehicleType = {"SUV", "COUPE", "SEDAN", "VAN"};
        int[][] sales = {
                {25, 15, 35},
                {25, 55, 35},
                {11, 20, 45},
                {17, 27, 25}

        };
        System.out.println("******************************************");
        System.out.println("VEHICLE SALES REPORT");
        System.out.println("******************************************");
        System.out.printf("%20s%10s%10s%10s\n", "JAN", "FEB", "MAR");

        for (int i = 0; i < vehicleType.length; i++) {
            System.out.printf("%20s%10d%10d%10d\n",vehicleType[i], sales[i][0], sales[i][1], sales[i][2] );


        }
    }
}
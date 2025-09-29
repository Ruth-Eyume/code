import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String vehicleType;
        String city;
        int totalNumberOfAccidents;


        System.out.println("Enter the accident vehicle type: ");
        vehicleType = scanner.nextLine();
        System.out.println("Enter the city: ");
        city = scanner.nextLine();
        System.out.println("Enter the total number of accidents: ");
        totalNumberOfAccidents = scanner.nextInt();
        scanner.nextLine();

        RoadAccidentReport roadAccidentReport = new RoadAccidentReport(vehicleType, city, totalNumberOfAccidents);
        roadAccidentReport.printAccidentReport();
        }
    }

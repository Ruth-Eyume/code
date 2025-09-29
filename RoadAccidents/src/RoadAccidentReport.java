public class RoadAccidentReport extends RoadAccidents{

    public RoadAccidentReport(String vehicleType, String city, int totalNumberOfAccidents) {
        super(vehicleType, city, totalNumberOfAccidents);

    }

    public void printAccidentReport(){
        System.out.println("Road Accident Report: ");
        System.out.println("***********************************");
        System.out.println("Vehicle Type: " +getVehicleType());
        System.out.println("City: " +getCity());
        System.out.println("Total Number of Accident: " + getTotalNumberOfAccidents());



    }

}

public abstract class RoadAccidents implements iRoadAccidents{
    String vehicleType;
    String city;
    int totalNumberOfAccidents;


    public RoadAccidents(String vehicleType, String city, int totalNumberOfAccidents) {

        this.vehicleType = vehicleType;
        this.city = city;
        this.totalNumberOfAccidents = totalNumberOfAccidents;
    }

    public String getVehicleType() {

        return vehicleType;
    }

    public String getCity() {
        return city;
    }

    public int getTotalNumberOfAccidents() {
        return totalNumberOfAccidents;
    }
}

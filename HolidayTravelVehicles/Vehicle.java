package HolidayTravelVehicles;

public class Vehicle {

    public String serialNumber;
    public String name;
    public String model;
    public int year;
    public String manufacturer;
    public float baseCost;
    private Salesperson salesPerson;

    public Vehicle(String serialNumber, String name, String model, int year, String manufacturer, float baseCost) {
        this.serialNumber = serialNumber;
        this.name = name;
        this.model = model;
        this.year = year;
        this.manufacturer = manufacturer;
        this.baseCost = baseCost;
    }

    public String getVehicle() {
        return serialNumber + " " + name + " " + model + " " + year + " " + manufacturer + " " + baseCost;
    }

}

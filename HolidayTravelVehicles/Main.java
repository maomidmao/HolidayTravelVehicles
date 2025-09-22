package HolidayTravelVehicles;

public class Main {

    public static void main(String[] args) {
        Vehicle car1 = new Vehicle("VIN987654321DEF", "F-150", "XLT SuperCrew", 2024, "Ford", 35000.0f);
        Vehicle car2 = new Vehicle("VIN1122334455GHJ", "3 Series", "330i Sedan", 2023, "BMW", 43000.0f);
        System.out.println(car1.getVehicle());
        System.out.println(car2.getVehicle());
    }
}
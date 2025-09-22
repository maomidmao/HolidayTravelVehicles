package HolidayTravelVehicles;

import java.util.ArrayList;

public class Salesperson {
    private String salespersonId;
    private String name;
    private String phoneNumber;
    private ArrayList<Invoice> invoices;
    private ArrayList<DealerOption> dealerOptions;
    private ArrayList<Vehicle> vehicles;

    public Salesperson(String salespersonId, String name, String phoneNumber) {
        this.salespersonId = salespersonId;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public String getSalespersonId() {
        return salespersonId;
    }
    public void setSalespersonId(String salespersonId) {
        this.salespersonId = salespersonId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public ArrayList<Invoice> getInvoices() {
        return invoices;
    }
    public void setInvoices(ArrayList<Invoice> invoices) {
        this.invoices = invoices;
    }

    public ArrayList<DealerOption> getDealerOptions() {
        return dealerOptions;
    }
    public void setDealerOptions(ArrayList<DealerOption> dealerOptions) {
        this.dealerOptions = dealerOptions;
    }

    public ArrayList<Vehicle> getVehicleRecords() {
        return vehicles;
    }
    public void setVehicleRecords(ArrayList<Vehicle> vehicles) {
        this.vehicles = vehicles;
    }


}

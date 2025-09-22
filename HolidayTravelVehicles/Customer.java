package HolidayTravelVehicles;

import java.util.ArrayList;

public class Customer {
    private String customerId;
    private String name;
    private String address;
    private String phoneNumber;
    private ArrayList<DealerOption> dealerOptions;
    private ArrayList<Invoice> invoices;

    public Customer(String customerId, String name, String address, String phoneNumber) {
        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.dealerOptions = new ArrayList<>();
        this.invoices = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public ArrayList<DealerOption> getDealerOptions() {
        return dealerOptions;
    }
    public void setDealerOptions(ArrayList<DealerOption> dealerOptions) {
        this.dealerOptions = dealerOptions;

    }
    
    public ArrayList<Invoice> getInvoices() {
        return invoices;
    }
    public void setInvoices(ArrayList<Invoice> invoices) {
        this.invoices = invoices;
    }
    
}

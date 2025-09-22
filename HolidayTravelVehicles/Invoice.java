package HolidayTravelVehicles;

import java.sql.Date;

public class Invoice {
    public String invoiceID;
    public Date date;
    public float finalPrice;
    public float taxes;
    public float licenseFees;
    public String infoTradeInVehicle;
    public float tradeInAllowance;
    public String informationOnThePurchasedVehicle;
    public float negotiatedPrice;
    public float applicableTaxes;
    private Salesperson salesPerson;
    private Customer customers;
    private Vehicle vehicles;

    public String customerFullInformation() {
        if (customers == null) {
            return "No customer linked.";
        } else {
            return "Customer ID: " + customers.getCustomerId() +
                    ", Name: " + customers.getName() +
                    ", Address: " + customers.getAddress() +
                    ", Phone: " + customers.getPhoneNumber();
        }
    }
}

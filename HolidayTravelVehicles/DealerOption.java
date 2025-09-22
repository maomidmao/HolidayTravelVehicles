package HolidayTravelVehicles;

public class DealerOption {
    private String optioncode;
    private String description;
    private Float price;
    private Customer customers;
    private Salesperson salesPerson;

    public DealerOption(String optioncode, String description, Float price) {
        this.optioncode = optioncode;
        this.description = description;
        this.price = price;
    }

    public String getOptioncode() {
        return optioncode;
    }

    public void setOptioncode(String optioncode) {
        this.optioncode = optioncode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

}

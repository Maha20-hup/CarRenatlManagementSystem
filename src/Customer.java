public class Customer {
    private int id;
    private String Name;
    private int Phone;
    private int RentedCarId;
    private int numberOfRentedDays;
    private static int count;
    private double totalPaid;

    Customer(int id, String Name, int Phone, int numberOfRentedDays) {
        this.id = id;
        this.Name = Name;
        this.Phone = Phone;
        this.RentedCarId = -1;
        this.numberOfRentedDays = 0;
        this.totalPaid = 0;
        count++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return Name;
    }

    public int getPhone() {
        return Phone;
    }

    public int getRentCardId() {
        return RentedCarId;
    }

    public void setRentedCarId(int rentedCarId) {
        RentedCarId = rentedCarId;
    }

    public void addTotalPaid(double amount) {
        this.totalPaid += amount;
    }

    public int getNumberOfRentedDays() {
        return numberOfRentedDays;
    }

    public double getTotalPaid() {
        return totalPaid;
    }

    public static int getCustomerCount() {
        return count;
    }

    public void setRentCarIde(int rentedCardIde) {
        this.RentedCarId = RentedCarId;
    }

    public void setNumberOfRentedDays ( int numberOfRentedDays){
        this.numberOfRentedDays = numberOfRentedDays;
    }

    public void setTotalPaid ( double totalPaid){
        totalPaid = totalPaid;
    }




}





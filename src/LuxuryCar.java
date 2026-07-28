public class LuxuryCar extends Car{
    private double insuranceFee = 1000;
    private int minimumRentalDays = 3;

    public LuxuryCar(int id, String brand, String model, int year, int pricePerDay, double insuranceFee, int minimumRentalDays) {
        super(id, brand, model, year, pricePerDay);
        this.insuranceFee = insuranceFee;
        setMinimumRentalDays(minimumRentalDays);
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    public int getMinimumRentalDays() {
        return minimumRentalDays;
    }

    public void setInsuranceFee(double insuranceFee) {
        if (insuranceFee >= 0) {
            this.insuranceFee = insuranceFee;
        }
    }

    public void setMinimumRentalDays(int minimumRentalDays ){
        if(minimumRentalDays > 3)
            this.minimumRentalDays = minimumRentalDays;
        else if (minimumRentalDays < 0) {
            this.minimumRentalDays = 3;
        }
    }

    @Override
    public double calculateRentalCost(int days) {
        return (days * getPricePerDay()) + insuranceFee;
    }

    @Override
    public void displayCar() {
        super.displayCar();
        System.out.println(" [Luxury Details] Insurance Fee: $" + insuranceFee + " | Min Rental Days: " + minimumRentalDays);
    }
}

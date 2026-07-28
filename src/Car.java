public class Car {
    private int id;
    private String brand;
    private String model;
    private int year;
    private int pricePerDay;
    private boolean available;
    private static int CarCount;
    private static final double TaxRate = 0.14;

    Car(int id, String brand,String model, int year, int pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year = year;
        setPricePerDay(pricePerDay);
        this.available = true;
        CarCount++;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public static int getCarCount() {
        return CarCount;
    }


    public static double getTaxRate() {
        return TaxRate;
    }


    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setPricePerDay(int pricePerDay) {
        if (pricePerDay > 0) {
            this.pricePerDay = pricePerDay;
        }
    }

    public void displayCar(){
        System.out.println("\n===== Car Information =====");
        System.out.println("Car ID: "+ getId());
        System.out.println("Car Brand: "+ getBrand());
        System.out.println("Car Model: "+ getModel());
        System.out.println("Car Year: "+ getYear());
        System.out.println("Car price per day: "+ getPricePerDay());
        System.out.println("Car Status: "+ (available ? "Available" : "Rented"));
    }

    public double calculateRentalCost(int days) {
        return days * pricePerDay;
    }


}

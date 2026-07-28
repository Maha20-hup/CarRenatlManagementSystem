import java.util.Scanner;
public class Main {

    private static double totalIncome = 0.0;

    public static void main (String[] args){

        int maxNumberOfCars = 20;
        int maxNumberOfCustomers = 20;

         Car[] cars = new Car[20];
         Customer [] customers = new Customer[20];

        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("============================");
            System.out.println("SPEEDWAYS RENTALS SYSTEM");
            System.out.println("============================");
            System.out.println("1.Add Regular Car");
            System.out.println("2.Add Luxury Car");
            System.out.println("3.Add Customer");
            System.out.println("4.Display All Cars");
            System.out.println("5.Display Available Cars");
            System.out.println("6.Rent a Car");
            System.out.println("7.Return a Car");
            System.out.println("8.Search Car by ID");
            System.out.println("9.Search Car by Brand");
            System.out.println("10.Display All Customers");
            System.out.println("0.Exit");

            System.out.print("enter  your choice (1 - 10): ");
            choice = sc.nextInt();

            sc.nextLine();

            switch (choice){
                case 1: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Brand: ");
                    String brand = sc.nextLine();

                    System.out.print("Enter Model: ");
                    String model = sc.nextLine();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();


                    int pricePerDay;
                    do {
                        System.out.print("Enter Price per day: ");
                        pricePerDay = sc.nextInt();
                    } while (pricePerDay <= 0);

                    addRegularCar(cars, id, brand, model, year, pricePerDay);
                    break;
                }

                case 2: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Brand: ");
                    String brand = sc.nextLine();

                    System.out.print("Enter Model: ");
                    String model = sc.nextLine();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();


                    int pricePerDay;
                    do {
                        System.out.print("Enter Price per day: ");
                        pricePerDay = sc.nextInt();
                    } while (pricePerDay <= 0);

                    System.out.print("Enter insurance fee: ");

                    int insuranceFee = sc.nextInt();

                    System.out.print("Enter rental days: ");
                    int minimumRentalDays = sc.nextInt();
                    addLuxuryCar(cars, id, brand, model, year, pricePerDay, insuranceFee, minimumRentalDays);
                    break;
                }

                case 3: {
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter customer Phone: ");
                    int phone = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter number of rented days: ");
                    int rentedDays = sc.nextInt();
                    sc.nextLine();

                    addCustomer(customers , id,name, phone,rentedDays);

                    break;
                }
                case 4:{
                       displayAllCars(cars);
                        break;
                    }

                case 5:
                    displayAvailableCars(cars);
                    break;

                case 6: {
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();
                    System.out.print("Enter Car ID: ");
                    int carId = sc.nextInt();
                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();
                    totalIncome += rentCar(customers, cars, customerId, carId, days);
                    break;
                }
                case 7:
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();
                    returnCar(customers, cars, customerId);
                    break;

                case 8: {
                    System.out.print("Enter Car ID:");
                    int id = sc.nextInt();
                    searchCarById(cars,id);
                    break;
                }

                case 9:
                    System.out.print("Enter Car Brand: ");
                    String brand = sc.nextLine();
                    searchCarByBrand(cars, brand);
                    break;

                case 10:
                    displayAllCustomers(customers, cars);
                    break;

                case 0:
                    System.out.println("\nThank you for using Speedway Rentals System!");
                    System.out.println("Total Customers Registered: " + Customer.getCustomerCount());
                    System.out.println("Total Cars in Fleet: " + Car.getCarCount());
                    System.out.println("Total Income Generated: $" + totalIncome);
                    break;

                default:
                    System.out.println("Invalid choice. Please choose a number between 0 and 10.");
                    break;
            }

        }while(choice!=0);

    }


    public static void addRegularCar(Car[] cars, int id, String brand , String model, int year, int pricePerDay){

        //check if array is full

        if(Car.getCarCount() == cars.length) {
            System.out.println("Cannot Add Car. Fleet is full");
            return;
        }
            //check if ID already exists
           for(int i = 0; i< Car.getCarCount() ; i++){
             if(cars[i].getId() == id)
                 System.out.println("Car ID already exists.");
             return;
           }

           //adding new car
         cars[Car.getCarCount()] = new Car(id, brand, model, year, pricePerDay);
        System.out.println("Regular car added successfully.");
        System.out.println("Car ID: " + id);

    }



    public static void addLuxuryCar( Car cars[],
                                     int id, String brand
                                     , String model, int year, int pricePerDay, double insuranceFee, int minimumRentalDays) {


        //check if array is full
        if (Car.getCarCount() == cars.length) {
            System.out.println("Cannot Add Car. Fleet is full");
            return;
        }
        // Check if ID already exists
        for (int i = 0; i < Car.getCarCount(); i++) {
            if (cars[i].getId() == id) {
                System.out.println("Car ID already exists.");
                return;
            }
        }
        //Adding Luxury Car
        cars[Car.getCarCount()] = new LuxuryCar(id, brand, model, year, pricePerDay, insuranceFee, minimumRentalDays);
        System.out.println("Luxury car added successfully.");
        System.out.println("Car ID: " + id);

    }

    public static void addCustomer(Customer customers[], int id , String name , int phone , int numOfRentedDys) {

        //check if array is full
        if (Customer.getCustomerCount() == customers.length) {
            System.out.println("Cannot Add Customer. Array is full");
            return;
        }

        for (int i = 0; i < Customer.getCustomerCount(); i++){
            if (customers[i].getId() == id){
                System.out.println("Customer ID already exists.");
                return;
            }
        }

        //Adding Customer

        customers[Customer.getCustomerCount()] = new Customer(id, name , phone, numOfRentedDys);
        System.out.println("Customer added successfully.");
        System.out.println("Customer Name: " + name);
        System.out.println("Customer ID: " + id);
        }



        public static void displayAllCars(Car [] cars){

            if(Car.getCarCount() == 0){
                System.out.println("No Available Cars");
                return;
            }

            for(int i = 0; i< Car.getCarCount(); i++){
                System.out.println("Car " + (i + 1));
                cars[i].displayCar();
        }
        }

        public static void displayAvailableCars(Car [] cars){
        int availabeCarCount = 0;
         for(int i = 0 ; i<Car.getCarCount() ; i++) {
             if (cars[i].isAvailable()){
                 cars[i].displayCar();
             availabeCarCount++;
         }
         }
         if(availabeCarCount == 0)
             System.out.println("No Available Cars;");

         else
             System.out.println("Number Of Available Cars: "+availabeCarCount );
        }


        public static void searchCarById(Car cars[], int id){

            Car foundCar = findCarById(cars, id);

            if (foundCar != null) {
                System.out.println("\n=== Car Details Found ===");
                foundCar.displayCar(); // طباعة كل تفاصيل السيارة
            } else {
                System.out.println("Error: Car with ID (" + id + ") not found.");
            }

        }



    private static Car findCarById(Car[] cars, int id) {
        for (int i = 0; i < Car.getCarCount(); i++) {
            if (cars[i] != null && cars[i].getId() == id) {
                return cars[i];
            }
        }
        return null;
    }


        public static void searchCarByBrand(Car cars[], String brand){
            int matches = 0;
            for(int i = 0; i<Car.getCarCount(); i++){
            if(cars[i].getBrand().equalsIgnoreCase(brand)){
                cars[i].displayCar();
                matches++;
            }
        }
            if(matches == 0)
              System.out.println("Car Brand Not Found.");
            else{
                System.out.println("Number Of Matching Cars: "+ matches);
            }


        }



        //find customer by ID
        private static Customer findCustomerById(Customer[] customers, int id) {
            for (int i = 0; i < Customer.getCustomerCount(); i++) {
                if (customers[i].getId() == id) {
                    return customers[i];
                }
            }
            return null;
        }
        // Rent a Car

    public static double rentCar(Customer[] customers, Car[] cars, int customerId, int carId, int days) {
        Customer customer = findCustomerById(customers, customerId);
        if (customer == null) {
            System.out.println("Error: Customer not found!");
            return 0.0;
        }

        if (customer.getRentCardId() != -1) {
            System.out.println("Error: Customer already holds a rented car!");
            return 0.0;
        }

        Car car = findCarById(cars, carId);
        if (car == null) {
            System.out.println("Error: Car not found!");
            return 0.0;
        }

        if (!car.isAvailable()) {
            System.out.println("Error: Car is currently not available!");
            return 0.0;
        }

        if (days <= 0) {
            System.out.println("Error: Rental days must be greater than zero.");
            return 0.0;
        }

        if (car instanceof LuxuryCar) {
            LuxuryCar luxCar = (LuxuryCar) car;
            if (days < luxCar.getMinimumRentalDays()) {
                System.out.println("Error: Luxury cars require a minimum rental period of "
                        + luxCar.getMinimumRentalDays() + " days.");
                return 0.0;
            }
        }

        // حساب التكلفة والضريبة (14%)
        double subTotal = car.calculateRentalCost(days);
        double tax = subTotal * Car.getTaxRate();
        double finalCost = subTotal + tax;

        // تحديث حالات الكائنات
        car.setAvailable(false);
        customer.setRentedCarId(car.getId());
        customer.setNumberOfRentedDays(days);
        customer.addTotalPaid(finalCost);

        // إيصال الحجز
        System.out.println("\n======== RENTAL RECEIPT ========");
        System.out.println("Customer Name: " + customer.getName());
        System.out.println("Car: " + car.getBrand() + " " + car.getModel());
        System.out.println("Rental Duration: " + days + " Days");
        System.out.println("Total Amount Paid: $" + finalCost);
        System.out.println("================================");

        // إرجاع قيمة المبلغ لزيادتها على الدخل الإجمالي
        return finalCost;
    }




    public static void returnCar(Customer[] customers, Car[] cars, int customerId) {
        Customer customer = findCustomerById(customers, customerId);
        if (customer == null) {
            System.out.println("Error: Customer not found!");
            return;
        }

        int rentedCarId = customer.getRentCardId();
        if (rentedCarId == -1) {
            System.out.println("Error: This customer currently holds no car to return.");
            return;
        }

        Car car = findCarById(cars, rentedCarId);
        if (car != null) {
            car.setAvailable(true); // إعادة السيارة لتكون متاحة
            customer.setRentedCarId(-1); //تفريغ الـ ID للعميل
            customer.setNumberOfRentedDays(0);

            System.out.println("Car returned successfully: " + car.getBrand() + " " + car.getModel()); //[cite: 1]
        }
    }


    public static void displayAllCustomers(Customer[] customers, Car[] cars) {
        if (Customer.getCustomerCount() == 0) {
            System.out.println("No customers registered in the system.");
            return;
        }

        System.out.println("\n--- Registered Customers List ---");
        for (int i = 0; i < Customer.getCustomerCount(); i++) {
            Customer c = customers[i];
            String rentedCarDetails = "None"; //

            if (c.getRentCardId() != -1) { // إذا كان يمتلك سيارة حالياً
                Car rentedCar = findCarById(cars, c.getRentCardId());
                if (rentedCar != null) {
                    rentedCarDetails = rentedCar.getBrand() + " " + rentedCar.getModel() + " (ID: " + rentedCar.getId() + ")";
                }
            }

            System.out.println("Customer ID: " + c.getId() +
                    " | Name: " + c.getName() +
                    " | Phone: " + c.getPhone() +
                    " | Rented Car: " + rentedCarDetails +
                    " | Total Paid So Far: $" + c.getTotalPaid());
        }
    }

    }



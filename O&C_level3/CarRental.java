class CarRental {
    String customerName;
    String carModel;
    int rentalDays;
    int costPerDay = 1000;

    
    CarRental(String name, String model, int days) {
        customerName = name;
        carModel = model;
        rentalDays = days;
    }

    void calculateCost() {
        int total = rentalDays * costPerDay;

        System.out.println("Customer: " + customerName);
        System.out.println("Car Model: " + carModel);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Total Cost: " + total);
    }

    public static void main(String[] args) {
        CarRental c = new CarRental("Ravi", "Swift", 5);
        c.calculateCost();
    }
}
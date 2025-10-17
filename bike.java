public class Bike extends Vehicle {
    public Bike(String model, double ratePerDay) {
        super(model, ratePerDay);
    }

    @Override
    public String getType() {
        return "Bike";
    }
}

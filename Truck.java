public class Truck extends Vehicle {
    public Truck(String model, double ratePerDay) {
        super(model, ratePerDay);
    }

    @Override
    public String getType() {
        return "Truck";
    }
}

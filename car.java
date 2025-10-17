public class Car extends Vehicle {
    public Car(String model, double ratePerDay) {
        super(model, ratePerDay);
    }

    @Override
    public String getType() {
        return "Car";
    }
}

public abstract class Vehicle {
    private String model;
    private double ratePerDay;

    public Vehicle(String model, double ratePerDay) {
        this.model = model;
        this.ratePerDay = ratePerDay;
    }

    public String getModel() {
        return model;
    }

    public double getRatePerDay() {
        return ratePerDay;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + " - " + model + " ($" + ratePerDay + " per day)";
    }
}

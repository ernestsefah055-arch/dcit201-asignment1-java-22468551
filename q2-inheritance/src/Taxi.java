// Name: Ernest Sefah Agyapong | Student ID: 22468551 | Question 1

public class Taxi extends Vehicle {
    private static final int TAXI_CAPACITY = 4;
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * 1.20 : fare;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + String.format(" | A/C: %s", acStatus);
    }
}

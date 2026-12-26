// Samuel Opoku Acheampong | 22472219 | Question 2

public class Taxi extends Vehicle {


    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * 1.20 : fare;
    }
    
    private boolean airConditioned;
    
    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }

}

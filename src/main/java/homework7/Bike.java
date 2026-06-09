package homework7;

/**
 * @author iajaniashvili
 */

public class Bike extends Vehicle {

    public Bike(String brand) {
        super(brand);
    }

    @Override
    public void start() {
        System.out.println(brand + " pedaling...");
    }
}
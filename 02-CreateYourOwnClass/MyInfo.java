class Car {
    private String brand;
    private int speed;

    public void setBrand(String newBrand) {
        this.brand = newBrand;
    }

    public void setSpeed(int newSpeed) {
        if (newSpeed < 0) {
            System.out.println("Speed cannot be negative. Set to 0.");
            this.speed = 0;
        } else {
            this.speed = newSpeed;
        }
    }

    public String getBrand() {
        return brand;
    }

    public int getSpeed() {
        return speed;
    }

    public void displayInfo() {
        System.out.println("Car brand: " + brand + ", Speed: " + speed + " km/h");
    }
}


public class MyInfo {
    public static void main(String[] args) {
        Car car = new Car();
        car.setBrand("Toyota");
        car.setSpeed(120);
        car.displayInfo();
    }
}

public class Car extends  Vehicle{
    @Override
    void startEngine() {
        System.out.println("Унанын кыймылдаткычы ишке кирди.");
    }

    private String fuelType;

    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);
        this.fuelType = fuelType;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("fuelType: " + fuelType);
        System.out.println();
    }
}

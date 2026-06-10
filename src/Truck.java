public class Truck  extends  Vehicle{
    @Override
    void startEngine() {
        System.out.println("Жук ташууучунун кыймылдаткычы ишке кирди.");
    }
     private double loadCapacity;

    public Truck(String brand, String model, int year, double loadCapacity) {
        super(brand, model, year);
        this.loadCapacity = loadCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("loadCapacity: " + loadCapacity);
        System.out.println();
    }
}

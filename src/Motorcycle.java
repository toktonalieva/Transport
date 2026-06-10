public class Motorcycle  extends  Vehicle{
    @Override
    void startEngine() {
        System.out.println("Мотоциклдын кыймылдаткычы ишке кирди.");
    }

    private boolean hasSidecar;

    public Motorcycle(String brand, String model, int year, boolean hasSidecar) {
        super(brand, model, year);
        this.hasSidecar = hasSidecar;
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }

    public void setHasSidecar(boolean hasSidecar) {
        this.hasSidecar = hasSidecar;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println("hasSidecar: " + hasSidecar);
        System.out.println();
    }
}

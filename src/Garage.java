public class Garage {
    private  String garageName;
    private  Vehicle[] vehicles;
    private  int vehicleCount;

    public Garage(String garageName, int capacity ) {
        this.garageName = garageName;
        this.vehicles = new Vehicle[capacity];
        this.vehicleCount = 0;
    }

    public void addVehicle(Vehicle vehicle){
        if(vehicleCount < vehicles.length){
            vehicles [vehicleCount] = vehicle;
            vehicleCount++;
        }else {
            System.out.println("Гаражда бош орун каган жок!");
        }
    }

    public void printAllVehicle(){
        System.out.println("--- " + garageName + " гаражындагы транспорттор ---");
        for (int i = 0; i < vehicleCount; i++) {
            vehicles[i].printInfo();
        }
    }

    public void startAllEngines(){
        System.out.println(" Гараждагы бардык каражаттарды иштетуу ");
        for (int i = 0; i < vehicles.length; i++) {
            vehicles[i].startEngine();

        }
    }
}

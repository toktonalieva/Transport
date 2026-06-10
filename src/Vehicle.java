public  abstract  class Vehicle {
    private String brand;
    private String model;
    private  int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    abstract void startEngine();

    void printInfo(){
        System.out.println("Band: " + brand +
                "\nModel: " + model +
                "\nYear: " + year);

    }
}

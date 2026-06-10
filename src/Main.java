//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
Garage garage = new Garage("Garage", 4);
Vehicle car1 = new Car("Toyota", "Camry",2022,"Бензин");
Vehicle car2 = new Car("Kia", "K5",2021,"Газ");

Vehicle moto = new Motorcycle("Bmw","R1250", 2023,false);
Vehicle truck = new Truck("Volvo", "GH16", 2020, 25.0);


garage.addVehicle(car1);
garage.addVehicle(car2);
garage.addVehicle(moto);
garage.addVehicle(truck);

garage.printAllVehicle();
garage.startAllEngines();
;

}

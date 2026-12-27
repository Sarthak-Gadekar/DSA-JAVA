// Grandparent -> Parent -> Child

class Vehicle 
{
    void start()
	{
        System.out.println("Vehicle started.");
    }
}

class Car extends Vehicle
{
    void drive()
	{
        System.out.println("Car is driving.");
    }
}

class ElectricCar extends Car
{
    void chargeBattery()
	{
        System.out.println("Electric car battery is charging.");
    }
}

class MultilevelInheritance 
{
    public static void main(String[] args) {
        ElectricCar tesla = new ElectricCar();
        tesla.start();         // From Vehicle
        tesla.drive();         // From Car
        tesla.chargeBattery(); // From ElectricCar
    }
}

interface Vechicle{
    void startEngine();
    void stopEngine();
    void getMileage();
}

class Car implements Vechicle{

    @Override
    public void startEngine() {
        System.out.println("Starting car engine");
    }

    @Override
    public void stopEngine() {
        System.out.println("Stopping car engine");
    }

    @Override
    public void getMileage() {
        System.out.println("car mileage is "+15);
    }
}

class Bike implements Vechicle{

    @Override
    public void startEngine() {
        System.out.println("Starting bike engine");
    }

    @Override
    public void stopEngine() {
        System.out.println("Stopping bike engine");
    }

    @Override
    public void getMileage() {
        System.out.println("bike mileage is "+25);
    }
}

class Truck implements Vechicle{

    @Override
    public void startEngine() {
        System.out.println("Starting Truck engine");
    }

    @Override
    public void stopEngine() {
        System.out.println("Stopping Truck engine");
    }

    @Override
    public void getMileage() {
        System.out.println("Truck mileage is "+5);
    }
}

interface ElectricVechicle{
    void chargeBattery();
    void stopEngine();
    void getMileage();
}
class ElectricCar implements ElectricVechicle{
    @Override
    public void chargeBattery() {
        System.out.println("Car Battery is Charging...");
    }

    @Override
    public void stopEngine() {
        System.out.println("Electric Car engine Stopped");
    }

    @Override
    public void getMileage() {
        System.out.println("Electric car mileage is "+100);
    }
}
class ElectricBike implements ElectricVechicle{

    @Override
    public void chargeBattery() {
        System.out.println("bike Battery is Charging...");
    }

    @Override
    public void stopEngine() {
        System.out.println("Electric Bike engine Stopped");
    }

    @Override
    public void getMileage() {
        System.out.println("Electric Bike mileage is "+150);
    }
}

interface Factory{
    Vechicle createFuelVehicle(String str);
    ElectricVechicle createElectricVehicle(String str);
}

class VechicleFactory implements Factory{

    public Vechicle createFuelVehicle(String str){
        if(str.equalsIgnoreCase("car")){
            return new Car();
        }
        else if(str.equalsIgnoreCase("bike")){
            return new Bike();
        }
        else if(str.equalsIgnoreCase("truck")) {
            return new Truck();
        }
        return null;
    }
    public ElectricVechicle createElectricVehicle(String str){
        if(str.equalsIgnoreCase("car")){
            return new ElectricCar();
        }
        else if(str.equalsIgnoreCase("bike")){
            return new ElectricBike();
        }
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        Factory factory1=new VechicleFactory();
        ElectricVechicle Ecar=factory1.createElectricVehicle("car");
        Ecar.chargeBattery();

        ElectricVechicle Ebike=factory1.createElectricVehicle("bike");
        Ebike.getMileage();

        Vechicle truck=factory1.createFuelVehicle("truck");
        truck.startEngine();


    }
}
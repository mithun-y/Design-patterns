interface Engine{
    void start();
}

class PetrolEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Starting Petrol Engine");
    }
}

class DeseilEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Starting Deseil Engine");
    }
}
class ElectricEngine implements Engine{

    @Override
    public void start() {
        System.out.println("Starting Electric Engine");
    }
}

abstract class Car{
    protected Engine engine;
    Car(Engine engine){
        this.engine=engine;
    }
    abstract void drive();
}

class SUV extends Car{
    public SUV(Engine engine){
        super(engine);
    }

    @Override
    public void drive() {
        engine.start();
        System.out.println("Driving SUV at highway");
    }
}

class Alto extends Car{

    Alto(Engine engine) {
        super(engine);
    }

    @Override
    public void drive() {
        engine.start();
        System.out.println("Driving seden on highway");
    }
}



public class Main {
    public static void main(String[] args) {

        Engine engine=new DeseilEngine();
        Car car1=new SUV(engine);

        car1.drive();

    }
}
interface Pizza{
    String getDescription();
    int getCost();
}

class BasicPizza implements Pizza{

    @Override
    public String getDescription() {
        return "Basic Pizza";
    }

    @Override
    public int getCost() {
        return 5;
    }
}

abstract class DecoratorPizza implements Pizza{
    protected Pizza decoratorPizza;

    DecoratorPizza(Pizza pizza){
        decoratorPizza=pizza;
    }

    public String getDescription(){
        return decoratorPizza.getDescription();
    }
    public int getCost(){
        return decoratorPizza.getCost();
    }
}

class CheesePizza extends DecoratorPizza{

    CheesePizza(Pizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return decoratorPizza.getDescription()+" Cheese";
    }

    @Override
    public int getCost() {
        return decoratorPizza.getCost()+2;
    }

}

class PannerPizza extends DecoratorPizza{

    PannerPizza(Pizza pizza) {
        super(pizza);
    }

    public String getDescription() {
        return decoratorPizza.getDescription()+" Panner";
    }

    @Override
    public int getCost() {
        return decoratorPizza.getCost()+4;
    }

}


public class Main {
    public static void main(String[] args) {


        Pizza pizza=new BasicPizza();

//        pizza=new PannerPizza(pizza);
        pizza=new CheesePizza(pizza);

        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());
    }
}
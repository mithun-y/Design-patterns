import java.util.Currency;

interface State{
    void insertCoin(VendingMachine vm);
    void pressButton(VendingMachine vm);
}

class NoCoinState implements State{

    public void insertCoin(VendingMachine vm){
        System.out.println("Coin inserted.");
        vm.setState(vm.getHasCoinState());
    }
    public void pressButton(VendingMachine vm){
        System.out.println("Coin Not Inserted");
    }
}

class HasCoinState implements State{


    @Override
    public void insertCoin(VendingMachine vm) {
        System.out.println("Coin already inserted");
    }

    @Override
    public void pressButton(VendingMachine vm) {
        System.out.println("Item Dispensed");
        vm.setState(vm.getNoCoinState());
    }
}

class VendingMachine{
    private NoCoinState noCoinState;
    private HasCoinState hasCoinState;
    State currentState;

    VendingMachine(){
        noCoinState=new NoCoinState();
        hasCoinState=new HasCoinState();
        currentState=noCoinState;
    }

    void setState(State state){
        currentState=state;
    }

    NoCoinState getNoCoinState(){
        return noCoinState;
    }

    HasCoinState getHasCoinState(){
        return hasCoinState;
    }

    public void insertCoin(){
        currentState.insertCoin(this);
    }
    public void pressButton(){
        currentState.pressButton(this);
    }

}

public class Main {
    public static void main(String[] args) {

        VendingMachine vm=new VendingMachine();
        vm.insertCoin();
        vm.insertCoin();
        vm.pressButton();
        vm.pressButton();


    }
}
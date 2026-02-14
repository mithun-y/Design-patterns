abstract class MoneyHandler {
    protected MoneyHandler nextHandler;

    public MoneyHandler() {
        this.nextHandler = null;
    }

    public void setNextHandler(MoneyHandler next) {
        this.nextHandler = next;
    }

    public abstract void dispense(int amount);
}

class ThousandHandler extends MoneyHandler{
    private int numNotes;
    public ThousandHandler(int numNotes){
        this.numNotes=numNotes;
    }

    @Override
    public void dispense(int amount) {
        int notesNeeded=amount/1000;

        if(notesNeeded>numNotes){
            notesNeeded=numNotes;
        } else{
            numNotes-=notesNeeded;
        }

        if (notesNeeded > 0)
            System.out.println("Dispensing " + notesNeeded + " x ₹1000 notes.");

        amount=(amount)-(1000*notesNeeded);
        if(amount>0 && nextHandler!=null){
             nextHandler.dispense(amount);
        } else{
            if(amount==0) return;
            System.out.println("Remaining amount of " + amount + " cannot be fulfilled (Insufficinet fund in ATM)");
        }
    }
}

class HundredHandler extends MoneyHandler{
    private int numNotes;
    public HundredHandler(int numNotes){
        this.numNotes=numNotes;
    }

    @Override
    public void dispense(int amount) {
        int notesNeeded=amount/100;

        if(notesNeeded>numNotes){
            notesNeeded=numNotes;
        } else{
            numNotes-=notesNeeded;
        }
        if (notesNeeded > 0)
            System.out.println("Dispensing " + notesNeeded + " x ₹100 notes.");

        amount=(amount)-(100*notesNeeded);
        if(amount>0 && nextHandler!=null){
            nextHandler.dispense(amount);
        } else{
            if(amount==0) return;
            System.out.println("Remaining amount of " + amount + " cannot be fulfilled (Insufficinet fund in ATM)");
        }
    }
}
public class Main {
    public static void main(String[] args) {
        MoneyHandler thousandHandler=new ThousandHandler(3);
        MoneyHandler hundredHandler=new HundredHandler(5);

        thousandHandler.setNextHandler(hundredHandler);
        hundredHandler.setNextHandler(null);

        thousandHandler.dispense(3600);
    }
}
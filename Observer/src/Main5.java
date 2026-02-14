import java.util.ArrayList;
import java.util.List;

interface Subject{
    void subscribe(Observer ob);
    void unsubscribe(Observer ob);
    void notifyUsers();
}


class StockExchange implements Subject{

    List<Observer> subscribers;
    private int price;

    public StockExchange(){
        subscribers=new ArrayList<>();
    }

    void changePrice(int price){
        this.price=price;
        notifyUsers();
    }

    @Override
    public void subscribe(Observer ob) {
        subscribers.add(ob);
    }

    @Override
    public void unsubscribe(Observer ob) {
        subscribers.remove(ob);
    }

    @Override
    public void notifyUsers() {
        for(Observer ob:subscribers){
            ob.update(price);
        }
    }
}



interface Observer{
    void update(double value);
}

class MobileAppUser implements Observer{

    @Override
    public void update(double value) {
        System.out.println("Stock price is now "+value);
    }
}
class WebDashboard implements Observer{

    @Override
    public void update(double value) {
        System.out.println("New stock value received: "+value);
    }
}
class EmailAlertSystem implements Observer{

    @Override
    public void update(double value) {
        System.out.println("Alert! Stock price changed to "+value);
    }
}


public class Main5 {
    public static void main(String[] args) {
        StockExchange se=new StockExchange();
        MobileAppUser user1=new MobileAppUser();
        WebDashboard user2=new WebDashboard();
        EmailAlertSystem user3=new EmailAlertSystem();

        se.subscribe(user1);
        se.subscribe(user2);

        se.changePrice(5);

        se.subscribe(user3);
        se.unsubscribe(user2);

        se.changePrice(125);
    }
}
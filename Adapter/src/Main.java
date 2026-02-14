interface PaymentProcessor{
    void pay(double amount,String currency);
    void refund(double amount);
}
class Currency{
    public double convert(String type,double amount){
        if(type=="dollar"){
            return 80*amount;
        }
        else if(type=="rubble"){
            return 3*amount;
        }
        else if(type=="yuan"){
            return 11*amount;
        }
        return amount;
    }
}

class CryptoAdapter implements PaymentProcessor{

    private CryptoPay cryptoPay;
    private Currency currencyConvert;
    CryptoAdapter(CryptoPay cryptoPay){
        currencyConvert=new Currency();
        this.cryptoPay=cryptoPay;
    }

    @Override
    public void pay(double amount,String currency) {

        cryptoPay.transfer(currencyConvert.convert(currency,amount));
    }

    @Override
    public void refund(double amount) {
        cryptoPay.rollback(amount);
    }
}

class PayPalAdapter implements PaymentProcessor{

    private PayPal payPal;
    private Currency currencyConvert;
    PayPalAdapter(PayPal payPal){
        currencyConvert=new Currency();
        this.payPal=payPal;
    }

    @Override
    public void pay(double amount,String currency) {
        payPal.sendPayment(currencyConvert.convert(currency,amount));
    }

    @Override
    public void refund(double amount) {
        payPal.reversePayment(amount);
    }
}

class StripeAdapter implements PaymentProcessor{

    private StripePay stripePay;
    private Currency currencyConvert;
    StripeAdapter(StripePay stripePay){
        currencyConvert=new Currency();
        this.stripePay=stripePay;
    }

    @Override
    public void pay(double amount,String currency) {
        stripePay.makeCharge(currencyConvert.convert(currency,amount));
    }

    @Override
    public void refund(double amount) {
        stripePay.cancelCharge(amount);
    }
}




class CryptoPay {
    public void transfer(double value){
        System.out.println("CrytoPay: tranfering:"+value);
    }
    public void rollback(double value){
        System.out.println("CrytoPay: rolling back:"+value);
    }
}
class StripePay {
    public void makeCharge(double value){
        System.out.println("CrytoPay: makeCharge:"+value);
    }
    public void cancelCharge(double value){
        System.out.println("CrytoPay: cancelCharge:"+value);
    }
}

class PayPal {
    public void sendPayment(double value){
        System.out.println("CrytoPay: sendPayment:"+value);
    }
    public void reversePayment(double value){
        System.out.println("CrytoPay: reversePayment:"+value);
    }
}

class client{

}

public class Main {
    public static void main(String[] args) {

        PaymentProcessor pay = new PayPalAdapter(new PayPal());
        pay.pay(300,"yuan");

        pay=new CryptoAdapter(new CryptoPay());
        pay.refund(100);
    }
}

class Calculator{
    private int val;
    private Calculator(int a){
        val=a;
    }

    public static Calculator start(int a){
        return new Calculator(a);
    }

    public Calculator add(int a){
        val+=a;
        return this;
    }
    public Calculator substract(int a){
        val-=a;
        return this;
    }

    public int result(){
        return val;
    }
}

public class Main {
    public static void main(String[] args) {
        int result=Calculator.start(4).add(6).substract(2).result();
        System.out.println(result);
    }
}
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Calculator {
    private int val;

    private Calculator(int val){
        this.val=val;
    }
    static Calculator start(int val){
        return new Calculator(val);
    }
    public Calculator add(int val){
        val+=val;
        return this;
    }
    public Calculator substract(int val){
        val-=val;
        return this;
    }
    public int build(){
        return val;
    }
}


public class Main{
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the basket size");
        int size=sc.nextInt();
        String[] arr=new String[size];


        for (int i=0;i<size;i++){
            System.out.println("Enter the name of the fruit");
            arr[i]=sc.next();
        }

        for (int i=0;i<size;i++){
            System.out.println((i+1)+" name of the fruit "+arr[i]);
        }

    }
}
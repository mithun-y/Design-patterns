interface Check{
    void show1();
}

class A implements Check{
    public void show1(){
        System.out.println("Hello from class A");
    }
}

abstract class B implements Check{
    abstract public void show1();
}
class C extends B{
    public void show1(){
        System.out.println("Hello form class C");
    }
}

public class Main{
    public static void main(String[] args) {
        Check a=new A();
        a=new C();

        a.show1();
    }
}
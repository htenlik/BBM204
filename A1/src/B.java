import P1.A;

public class B extends A{

    public int f5 = f2;
    public static void A(){
        A a = new A();
        int f2a = a.f2;

        B b = new B();
        int f2b = b.f2;

    }

}

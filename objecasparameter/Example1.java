class A {
    void m1(B arg1) {
        System.out.println(arg1.i);
    }
}

class B {
    int i;

    B(int i) {
        this.i = i;
    }
}

public class Example1 {

    public static void main(String[] args) {
        B b1 = new B(10);
        B b2 = new B(20);
        A a1 = new A();
        a1.m1(b1);
        a1.m1(b2);
        a1.m1(new B(30));

    }

}

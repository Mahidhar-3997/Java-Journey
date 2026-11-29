class C {
    int i;

    C(int i) {
        this.i = i;
    }

    void m1(B arg1) {
        System.out.println(i);
        System.out.println(this.i);
        System.out.println(arg1.i);
    }
}

public class Example2 {

    public static void main(String[] args) {
        B b1 = new B(10);
        C c1 = new C(20);
        c1.m1(b1);

    }

}

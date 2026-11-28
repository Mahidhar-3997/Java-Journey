class D {
    int i;

    D(int i) {
        this.i = i;
    }

    void m1(D arg1) {
        System.out.println(i);
        System.out.println(this.i);
        System.out.println(arg1.i);
    }
}

public class Example3 {

    public static void main(String[] args) {
        D d1 = new D(10);
        D d2 = new D(20);
        d1.m1(d1);
        d2.m1(d2);
        d2.m1(new D(30));

    }

}

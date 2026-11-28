
public class AutoUnBoxing1 {
    public static void main(String[] args) {
        Integer a = 10;
        int b = a;
        System.out.println("wrapper (non-primitive " + a);
        System.out.println("primitive data " + b);
        Integer c = 20;
        int d = c.intValue();// before jdk 1.5 unboxing;
        System.out.println("wrapper (non-primitive " + c);
        System.out.println("primitive data " + d);
        // int n = new Integer(30);//Auto unboxing
        // System.out.println("primitive data "+n);

    }

}

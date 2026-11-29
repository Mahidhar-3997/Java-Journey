
public class AutoBoxing1 {
    public static void main(String[] args) {
        int a = 10;
        Integer b = a;
        System.out.println("primitive data" + a);
        System.out.println("non primitive (wrapper type)" + b);
        int c = 20;
        Integer d = Integer.valueOf(c);// before jdk 1.5 version
        System.out.println("primitive data" + c);
        System.out.println("non primitive (wrapper type)" + d);
        Integer n = 10;// autoboxing;
        System.out.println(n);
    }

}

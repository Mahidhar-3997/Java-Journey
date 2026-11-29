public class AutoUnBoxing2 {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Integer a = 10;
        m1(a);

    }

    public static void m1(int i) {
        System.out.println("m1 (int i)=" + i);
    }

    public static void m1(Object i) {
        System.out.println("m1 (object i)=" + i);
    }

}

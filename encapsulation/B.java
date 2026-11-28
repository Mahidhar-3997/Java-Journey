
public class B {
    public static void main(String[] args) {
        A a = new A(10);
        System.out.println(a.GetI());
        a.SetI(100);
        System.out.println(a.GetI());
        // System.out.println(a.i);//CTE
        // a.i = 100;//CTE
        // System.out.println(a.i);//CTE

    }

}

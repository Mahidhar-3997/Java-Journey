
public class Example2 {
    public static void main(String[] args) {
        Book1 b1 = new Book1();
        // object is created and reference also created to store address
        b1.pages = 100;
        System.out.println(b1.pages);
        System.out.println(b1);
        b1 = new Book1();
        // here object is created but reference is same here b1 reference is different
        System.out.println(b1.pages);
        System.out.println(b1);

    }

}

class Book1 {
    int pages;
}
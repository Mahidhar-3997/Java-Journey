
public class Example1 {
    public static void main(String[] args) {
        Book b1;
        // reference variable is creates to store object address
        b1 = new Book();
        // object is created and address stored in reference variable
        b1.pages = 100;
        System.out.println(b1.pages);
        Book b2 = b1;
        // another reference is create not object and it is stored in b2 variable
        b2.pages = 250;
        System.out.println(b1.pages);

    }

}

class Book {
    int pages;
}

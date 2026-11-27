
public class AbandonObject {
    public static void main(String[] args) {
        Book2 b1 = new Book2();
        b1.pages = 250;
        System.out.println(b1.pages);
        b1 = null;
        /*
         * b1.pages= 300;
         * System.out.println(b1.pages);
         * 
         * above two throw and error once we assign a null to an object
         * it is ready to remove from the garbage collect when it is invoked
         *
         * to make object as abandon object assign null to reference.
         *
         */

    }

}

class Book2 {
    int pages;
}


public class Driver {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Car c1 = new Car("BMW", 24335, "Blue", new Engine(2999));
        c1.display();
        c1.e.cc = 3999;
        c1.display();

    }

}

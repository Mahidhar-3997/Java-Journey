public class Mobile {
    String name;
    String color;
    double price;
    Sim s;

    public Mobile(String name, String color, double price) {
        this.name = name;
        this.color = color;
        this.price = price;
    }

    public void insertSim(Sim s) {
        this.s = s;
    }

    public void display() {
        System.out.println(name + "\n" + color + "\n" + price);
        if (s != null) {
            System.out.println(s.name + "\n" + s.num);
        } else {
            System.out.println("sim is not inserted");
        }
    }
}
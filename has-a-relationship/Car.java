
public class Car {
    String name;
    int num;
    String color;
    Engine e;

    public Car(String name, int num, String color, Engine e) {
        this.name = name;
        this.num = num;
        this.color = color;
        this.e = e;
    }

    public void display() {
        System.out.println(name + "\n" + num + "\n" + color + "\n" + e.cc);
    }
}
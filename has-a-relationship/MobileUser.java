public class MobileUser {
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Mobile m1 = new Mobile("vivo", "black", 27000);
        m1.display();
        m1.insertSim(new Sim("airtel", 987654567));
        m1.display();

    }

}

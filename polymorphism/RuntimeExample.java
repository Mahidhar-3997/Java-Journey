
public class RuntimeExample  {
    public static void main(String[] args) {
		
		Animal d1=new Dog();
		d1.shout();

	}

}
class Animal{
	void shout() {
		System.out.println("make different sounds");
	}
}
class Dog extends Animal{
	
	
	void shout() {
		System.out.println("dog is barking");
	}
}



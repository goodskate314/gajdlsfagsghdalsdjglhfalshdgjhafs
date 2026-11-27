public class Person {
	String height;
	String name;
	int age;
	boolean old;
	
	public Person(String height, String name, int age) {
		this.height = height;
		this.name = name;
		this.age = age;
		this.old = (age > 18 ? true : false);
	}
	
	@Override public String toString() {
		String isOld = (old ? "yes" : "no");
		return "memory address: %s\nheight: %s\nname: %s\nage: %d\nold: %s".formatted(super.toString(), height, name, age, isOld);
	}
	
	public static void main(String[] args) {
		Person npesta = new Person("tall", "nathan pesta", 24);
		System.out.println(npesta);
	}
}

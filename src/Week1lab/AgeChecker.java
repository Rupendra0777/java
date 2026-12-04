package Week1lab;

public class AgeChecker {

	public static void main(String[] args) {
		double age = 20;

		if (age < 0) {
			System.out.println("Age is invalid");
		} else if (age < 3) {
			System.out.println("Infant");
		} else if (age >= 5 && age < 12) {
			System.out.println("Child");
		} else if (age >= 3 && age <= 5) {
			System.out.println("Toddler");
		} else if (age >= 12 && age < 18) {
			System.out.println("Young adult");
		} else if (age >= 68) {
			System.out.println("Pensioner");
		} else {
			System.out.println("Adult");
		}
	}

}

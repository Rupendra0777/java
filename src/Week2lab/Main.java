package Week2lab;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Person alice = new Person("rupendra", 20);
		System.out.println(alice);// we get reference
		System.out.println(alice.getAge());
		System.out.println(alice.getName());
		
		alice.setAge(21);
		System.out.println(alice.getAge());
		
		alice.setName("dhungana");
		System.out.println(alice.getName());
		
		alice.haveBirthday();
		alice.getAge();
		System.out.println(alice.getAge());
		//greet birthday
		alice.haveBirthday();
		alice.getAge();
		System.out.println(alice.getAge());
		
		// Greeting a friend
		Person rob = new Person("Robert", 71);
		alice.greet(rob);
		System.out.println(alice.greet(rob));
		
		alice.yearsUntilRetirement();
		rob.yearsUntilRetirement();
		
		//Vector v1 = new Vector(2,5);
		//Vector v2 = new Vector(3,4);
		Vector v1 = new Vector(3, 4);
		Vector v2 = new Vector(9, 10);
		
		
		
		System.out.println(v1.getX());
		
		Vector result = v1.add(v2);
		
		System.out.println(result);
		System.out.println(result.getX());
		System.out.println(result.getY());
		
		Vector result1 = v1.subtract(v2); //
		
		System.out.println(result);
		System.out.println(result1.getX());
		System.out.println(result1.getY());
		
		Vector scaled = v1.scale(2);
		System.out.println(scaled);
		System.out.println(scaled.getX());
		
		double len = v2.length();
		System.out.println(len);

		//rectangle
		
		Rectangle rectangle = new Rectangle(v1, v2);
		
		System.out.println("width: " + rectangle.getWidth());
		System.out.println("Height: " + rectangle.getHeight());
        System.out.println("Area: " + rectangle.getArea());
        
        //circle
        



	} 

}

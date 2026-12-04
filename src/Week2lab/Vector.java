package Week2lab;

public class Vector {
	double x ;
	double y ;
	Vector(double x , double y ){
		this.x = x ;
		this.y = y ;
		
	}
	double getX() {
		return x;
	}
	double getY() {
		return y;
	}
	Vector add(Vector other) { 
		//Vector is return type ,this method returns a vector object
		// add is the method name 
		// accept another vector object as a parameter
		double x = this.x + other.x;
		double y = this.y + other.y;
		return new Vector(x,y);
		
	}
	Vector subtract(Vector other) {
		double x = this.x - other.x;
		double y = this.y - other.y;
		return new Vector(x,y);
		
	}
	Vector scale(double factor) {
		double x = this.x * factor;
		double y = this.y * factor;
		return new Vector(x,y);
		
	}
	double length() {
		double result1 = Math.sqrt(Math.pow(x,2) + Math.pow(y,2));
		return  result1;
	}
	
}

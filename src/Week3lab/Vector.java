package Week3lab;

public class Vector {
	int x;
	int y;
	Vector(int x, int y){
		this.x = x;
		this.y = y;
	}
	int getX() {
		return x;
	}
	int getY() {
		return y;
	}
	double len() {
		return Math.sqrt(x^2 + y^2);
	}

}

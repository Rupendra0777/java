package Week2lab;

public class Circle {
	double radius;
	Vector center;
	Circle(double radius, Vector center){
		this.radius = radius;
		this.center = center;
	}
	double getDiameter() {
		return radius * 2;
	}
	double getArea() {
		return Math.PI * Math.pow(radius, 2);
	}
    // Check whether a point is inside the circle
    boolean contains(Vector point) {
        return point.subtract(center).length() <= radius;
    }
    // Return the bounding rectangle
    Rectangle boundingBox() {
        Vector offset = new Vector(radius, radius);

        Vector v1 = center.subtract(offset);
        Vector v2 = center.add(offset);

        return new Rectangle(v1, v2);
    }
	
}

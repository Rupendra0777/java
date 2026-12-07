package Week3lab;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class VectorTest {
	Vector v1 = new Vector(3,4);
	

	@Test
	void testX() {
		//fail("Not yet implemented");
		assertEquals(3,v1.getX(), "put valid input");
	}
	@Test
	void testY() {
		assertEquals(3,v1.getY(), "inivalid");
	}
	

}

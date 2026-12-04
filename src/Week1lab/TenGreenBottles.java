package Week1lab;

public class TenGreenBottles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word;
		for (int n = 10; n > 0; n--) {
			if ( n == 1) {
				word = "bottle";
			}else {
				word = "bottles";
			}
            System.out.println(n + " green " + word + " hanging on the wall,");
            System.out.println(n + " green " + word + " hanging on the wall,");
            System.out.println("And if one green bottle should accidentally fall,");
            if (n-1 == 1) {
            	word = "bottle";
            }else {
            	word = "bottles";
            }
            System.out.println("There'll be " + (n - 1) + " green " + word + " hanging on the wall.");
            System.out.println();
		}

	}

}
	
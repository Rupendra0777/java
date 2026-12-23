package Week5lab;

import java.util.HashMap;
import java.util.Map;

public class MapPrinterMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Map<String, String> contacts = new HashMap<>();
        contacts.put("rup", "0978009990");
        System.out.println("print contact names");
        MapPrinter.printKeys(contacts);
        MapPrinter.printValues(contacts);
        MapPrinter.printPairs(contacts);
        
	}

}


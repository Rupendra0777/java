package Week3lab;

public class VendingMachineMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		VendingMachine machine = new VendingMachine();
		
		//manual testing
		 	
		System.out.println(machine.getBalance());  //initial balance and revenue in  0 
		System.out.println(machine.getRevenue());
		
		machine.insertCoin();  //then we insert the coin and the balance get increase but revenue remains same
		
		System.out.println(machine.getBalance());  // balance is increase by 1
		 
		System.out.println(machine.refund()); //make refund now it again balance gets 0 
		
		System.out.println(machine.getBalance());
		
		machine.insertCoin();
		machine.insertCoin();
		machine.insertCoin();
		System.out.println(machine.getBalance());
		
		machine.vendCandyBar();
		
		System.out.println(machine.getRevenue());
		System.out.println(machine.getBalance()); 
		System.out.print(machine.getCandyCapacity());
		
		

	}

}

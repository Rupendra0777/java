package Week3lab;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class VendingMachineTest {
	@Test
	public void testInitialbalance() {
		VendingMachine machine = new VendingMachine();
		//machine.insertCoin();
		assertEquals(0,machine.getBalance());
	}
	@Test
	public void testInitialRevenue() {
		VendingMachine machine = new VendingMachine();
		machine.insertCoin();
		machine.insertCoin();
		machine.insertCoin();
		assertEquals(3,machine.getBalance());
		
		
	}
	@Test
	public void vendRefund() {
		VendingMachine machine = new VendingMachine();
		machine.insertCoin();
		machine.insertCoin();
		machine.insertCoin();
		assertEquals(3,machine.refund());
		//assertEquals(3,machine.getBalance());
		assertEquals(0,machine.getBalance());
		
		
	}
	@Test
	public void testVendSuccess() {
		VendingMachine machine = new VendingMachine();
		machine.insertCoin();
		machine.insertCoin();
		machine.insertCoin();
		assertTrue(machine.vendCandyBar());

	}
	@Test
	public void testVendFailure() {
		VendingMachine machine = new VendingMachine();
		machine.insertCoin();
		machine.insertCoin();
		//machine.insertCoin();
		assertFalse(machine.vendCandyBar());

	}
	
}
	
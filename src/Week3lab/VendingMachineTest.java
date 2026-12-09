package Week3lab;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class VendingMachineTest {
@Test
public void testInitialbalance() {
	VendingMachine machine = new VendingMachine();
	machine.insertCoin();
	machine.insertCoin();
	machine.insertCoin();
	assertEquals(3,machine.getBalance());
}
}

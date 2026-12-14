package Week4lab;

public class Main {

    public static void main(String[] args) {

        // Create a User object
        User user1 = new User("rupendra", "12345");

        
        BankAccount account1 = new BankAccount("ACC101", user1);

        System.out.println("Account Number: "
                + account1.getAccountNumber());

        System.out.println("Account Holder: "
                + account1.getAccountHolder().getUsername());
        

       
        account1.deposit(5000);

        System.out.println("Balance: "
                + account1.getBalance());
        
        Person person = new Person("rups", 20);
        System.out.print(person.getAge());
        //person.name = "rupendra";
        System.out.print(user1.getUsername());
        
        //GuessingGame game = new GuessingGame(50);
        //game.guess(50);
        //System.out.println(game);
        
     
    }
}
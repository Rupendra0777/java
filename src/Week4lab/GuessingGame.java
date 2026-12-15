
package Week4lab;

public class GuessingGame {
    private final int correctNumber;
    private int guessesRemaining;
    private boolean won;
    private boolean over;
    
    public GuessingGame(int correctNumber) {
        this.correctNumber = correctNumber;
        this.guessesRemaining = 10;
        this.won = false;
        this.over = false;
    }
    
    public int getGuessesRemaining() {
        return guessesRemaining;
    }
    
    public boolean isOver() {
        return over;		
    }
    
    public boolean isWon() {
        return won;
    }
    
    public void guess(int guessedNumber) {
        if(over) {
            System.out.println("The game is over, you can't guess now!");
        } else {
            if(guessedNumber == correctNumber) {
                System.out.println("Correct!");
                won = true;
                over = true;
            } else if(guessedNumber > correctNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Too low!");
            }
            
            guessesRemaining--;
            if(guessesRemaining == 0) {
                over = true;
            }
        }
    }
    
    public void printCorrectNumber() {
        if(over) {
            System.out.println("The correct number is " + correctNumber);
        } else {
            System.out.println("The game is not over yet!");
        }
    }
}


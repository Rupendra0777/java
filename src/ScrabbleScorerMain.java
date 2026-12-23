package Week5lab;

import java.util.Arrays;
import java.util.List;

public class ScrabbleScorerMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        ScrabbleScorer scorer = new ScrabbleScorer();
        System.out.println("Word 'JAVA': " + scorer.scoreForWord("JAVA"));     // Expected: 14
        List<String> words = Arrays.asList("CAT", "QUIZ", "JAVA", "DOG");
        System.out.println("Highest word: " + scorer.highestScoringWord(words)); // Expected: QUIZ
        
	}

}

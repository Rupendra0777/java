package Week5lab;

import java.util.*;

public class ScrabbleScorer {
    private final Map<Character, Integer> tileScores;

    public ScrabbleScorer() {
        char[] tiles = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

        // TODO: initialise the array of individual letter scores
        int[] scores = {1, 3, 3, 2, 1, 4, 2, 4, 1, 8, 5, 1, 3, 1, 1, 3, 10, 1, 1, 1, 1, 4, 4, 8, 4, 10};

        // TODO: create the 'tileScores' map
        tileScores = new HashMap<>();

        // TODO: populate the 'tileScores' map using the 'tiles'
        // and 'scores' arrays. Use a for loop that iterates over both arrays to create
        // the HashMap.
        for (int i = 0; i < tiles.length; i++) {
            tileScores.put(tiles[i], scores[i]);
        }
    }

    public int scoreForTile(char tile) {
        // TODO: convert the tile to an uppercase character. Use the toUpperCase(char) method of
        // the Character class
    	char upperTile = Character.toUpperCase(tile);
        // TODO: check if the 'tileScores' map contains this tile
        // TODO: get the tile score from the 'tileScores' map
        if (tileScores.containsKey(upperTile)) {
            // 3. Get and return the tile score from the 'tileScores' map
            return tileScores.get(upperTile);
        }
        return 0;
    }

    public int scoreForWord(String word) {
        char[] tiles = word.toCharArray();

        // TODO: calculate the total score of the tiles
        int totalScore = 0;
        for(char tile : tiles) {
        	totalScore += scoreForTile(tile);
        }
        return totalScore;
    }
    public String highestScoringWord(List<String> words) {
        if (words == null || words.isEmpty()) {
            return null;
        }

        String bestWord = null;
        int highestScore = -1;

        for (String word : words) {
            int currentScore = scoreForWord(word);
            if (currentScore > highestScore) {
                highestScore = currentScore;
                bestWord = word;
            }
        }

        return bestWord;
    }



}

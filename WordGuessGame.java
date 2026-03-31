import java.util.*;

public class WordGuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] words = {"java", "python", "coding", "developer", "project"};
        Random rand = new Random();

        String word = words[rand.nextInt(words.length)];
        char[] guessed = new char[word.length()];
        Arrays.fill(guessed, '_');

        int attempts = 6;
        ArrayList<Character> usedLetters = new ArrayList<>();

        System.out.println("=== WORD GUESSING GAME ===");
        System.out.println("Word length: " + word.length());

        while (attempts > 0) {
            System.out.print("\nWord: ");
            for (char c : guessed) {
                System.out.print(c + " ");
            }

            System.out.println("\nUsed letters: " + usedLetters);
            System.out.print("Guess a letter: ");
            char letter = sc.next().toLowerCase().charAt(0);

            if (usedLetters.contains(letter)) {
                System.out.println("You already guessed this letter!");
                continue;
            }

            usedLetters.add(letter);
            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == letter) {
                    guessed[i] = letter;
                    found = true;
                }
            }

            if (!found) {
                attempts--;
                System.out.println("Wrong guess! Attempts left: " + attempts);
            }

            if (String.valueOf(guessed).equals(word)) {
                System.out.println("\nYou won! The word is: " + word);
                sc.close();
                return;
            }
        }

        System.out.println("\nYou lost! The word was: " + word);
        sc.close();
    }
} 
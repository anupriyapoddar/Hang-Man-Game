import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        String filePath = "words.txt";
        ArrayList<String> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line.trim());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file !");
        } catch (IOException e) {
            System.out.println("Something went Wrong !");

        }
        Random random = new Random();
        String word = words.get(random.nextInt(words.size()));

        final int MAX_WRONG = 9;


        Scanner sc = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        System.out.println("***************************");
        System.out.println("Welcome to JAVA HangMan !!!");
        System.out.println("***************************");

        while (wrongGuesses < MAX_WRONG && wordState.contains('_')) {

            System.out.print(getHangmanArt(wrongGuesses));

            System.out.print("word: ");

            for (char ch : wordState) {
                System.out.print(ch + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            if (word.indexOf(guess) >= 0) {
                System.out.println("correct guess ! ✅✅✅\n");

                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        wordState.set(i, guess);
                    }
                }
            } else {
                wrongGuesses++;
                System.out.println("❌❌❌ wrong guess ! ❌❌❌\n");
            }
        }
        if (!wordState.contains('_')) {
            System.out.println("🎉 YOU WON !!!");
            System.out.println("The word was: " + word + " </>👩🏻‍💻");
        }
        else {
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println(" GAME OVER !!! 🔚");
            System.out.println("The word was: " + word + " </>👩🏻‍💻");
        }

        sc.close();
    }

    static String getHangmanArt(int wrongGuesses) {

        return switch (wrongGuesses) {
            case 0 -> """
                    
                    
                    
                    """;
            case 1 -> """
                     0
                    
                    
                    """;
            case 2 -> """
                     0
                     |
                    
                    """;
            case 3 -> """
                     0
                    /|
                    
                    """;
            case 4 -> """
                     0
                    /|\\
                    
                    """;
            case 5 -> """
                     0
                    /|\\
                    /
                    """;
            case 6 -> """
                     0
                    /|\\
                    / \\
                    """;
            case 7 -> """
                     0
                    /|\\
                     -
                    / \\
                    """;
            case 8 -> """
                     0
                    /|\\
                     -
                    / \\
                    X  
                    """;
            case 9 -> """
                     0
                    /|\\
                     -
                    / \\
                    X  X
                    """;
            default -> "";
        };
    }
}

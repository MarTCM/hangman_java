import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

abstract public class Game {

    String wordsPath;
    String word;
    int wrongGuesses;
    int maxWrongGuesses;
    char letter;
    boolean isFilled;
    ArrayList<Character> wordState;
    Scanner scanner;

    Game(Scanner scanner) {
        this.wrongGuesses = 0;
        this.maxWrongGuesses = 6;
        this.isFilled = false;
        this.wordState = new ArrayList<>();
        this.scanner = scanner;
    }

    public void startGame() {
        initWord();
        initWordState();

        gameLoop();
        printResult();

    }

    private void gameLoop() {

        while (this.wrongGuesses < this.maxWrongGuesses && !this.isFilled) {
            printBoard();
            checkLetter();
            checkIsFilled();
        }
    }

    private void initWord() {

        ArrayList<String> words = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(this.wordsPath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                words.add(line.trim());
            }

            Random random = new Random();
            this.word = words.get(random.nextInt(words.size())).toUpperCase();
        }

        catch(FileNotFoundException e) {
            System.out.println("Could not find file.");
        }

        catch(IOException e) {
            System.out.println("Something went wrong!");
        }

    }

    private void initWordState(){

        for(int i = 0; i < this.word.length(); i++) {
            this.wordState.add('_');
        }
    }

    private void checkLetter() {
        if(this.word.indexOf(this.letter)>=0) {
            for (int i = 0; i < this.wordState.size(); i++) {
                if(this.word.charAt(i) == this.letter) {
                    this.wordState.set(i,this.letter);
                }
            }
        }
        else {
            this.wrongGuesses++;
            System.out.println("You got it wrong");
        }
    }

    private void checkIsFilled(){
        this.isFilled = true;
        for (Character character: this.wordState) {
            if (character == '_') {
                this.isFilled = false;
            }
        }
    }

    private void printBoard() {

        for (Character character : this.wordState) {
            System.out.printf("%c ", character);
        }
        System.out.println();

        System.out.printf("%d wrong guesses left!\n", maxWrongGuesses - wrongGuesses);
        System.out.print("Guess a letter: ");
        this.letter = scanner.next().toUpperCase().charAt(0);
    }

    private void printResult() {
        if (this.wrongGuesses >= this.maxWrongGuesses) {
            System.out.println("You LOST!");
            System.out.printf("The word was %s\n", this.word);
        }
        else {
            for (Character character : this.wordState) {
                System.out.printf("%c ", character);
            }
            System.out.println();
            System.out.println("You WON!");
        }
    }
}

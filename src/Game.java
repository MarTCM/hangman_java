import java.util.ArrayList;
import java.util.Scanner;

public class Game {
    String word;
    int wrongGuesses;
    int maxWrongGuesses;
    char letter;
    boolean isFilled;
    ArrayList<Character> wordState;
    Scanner scanner;

    Game() {
        this.wrongGuesses = 0;
        this.maxWrongGuesses = 6;
        this.isFilled = false;
        this.wordState = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void startGame() {
        initGame();
        initWordState();

        gameLoop();
        printResult();

        scanner.close();
    }

    private void gameLoop() {

        while (this.wrongGuesses < this.maxWrongGuesses && !this.isFilled) {
            printBoard();
            checkLetter();
            checkIsFilled();
        }
    }

    private void initGame() {

        System.out.print("Type the word to guess: ");
        this.word = scanner.nextLine().toUpperCase();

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

        System.out.print("Guess a letter: ");
        this.letter = scanner.next().toUpperCase().charAt(0);
    }

    private void printResult() {
        if (this.wrongGuesses >= 6) {
            System.out.println("You LOST!");
        }
        else {
            System.out.println("You WON!");
        }
    }
}

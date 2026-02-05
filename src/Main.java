import java.util.Scanner;

public class Main {
    static public void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int choice;
        Game game = null;
        boolean running = true;

        while(running) {
            System.out.println("*****************");
            System.out.println("  JAVA HANGMAN");
            System.out.println("*****************");
            System.out.println("1- Easy Game");
            System.out.println("2- Medium Game");
            System.out.println("3- Hard Game");
            System.out.println("0- Quit");
            System.out.print("Choose game mode: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice) {
                case 0 -> running = false;
                case 1-> game = new easyGame(scanner);
                case 2-> game = new mediumGame(scanner);
                case 3-> game = new hardGame(scanner);
                default -> System.out.println("Select a valid option!");
            }

            if(game != null) {
                game.startGame();
                game = null;
            }

        }
        scanner.close();

    }
}

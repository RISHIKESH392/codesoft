import java.util.*;
public class Numgame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int score = 0;
        System.out.print("Enter number of rounds you want to play: ");
        int rounds = sc.nextInt();
        for (int r = 1; r <= rounds; r++) {
            int number = rand.nextInt(100) + 1;
            int attempts = 5;
            System.out.println("\nRound " + r + ": Guess the number between 1 and 100 (You have " + attempts + " attempts)");
            while (attempts > 0) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                if (guess == number) {
                    System.out.println("🎉 Correct! You guessed the number!");
                    score++;
                    break;
                } else if (guess > number) {
                    System.out.println("Too high!");
                } else {
                    System.out.println("Too low!");
                }
                attempts--;
            }
            if (attempts == 0) {
                System.out.println("❌ Out of attempts! The number was " + number);
            }
        }
        System.out.println("\nGame Over! Your final score: " + score + "/" + rounds);
        sc.close();
    }
}

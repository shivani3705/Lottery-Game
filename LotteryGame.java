import java.util.Scanner;

public class LotteryGame {
    public static void main(String[] args) {
        // Generate a random two-digit lottery number (10 to 99)
        int lottery = (int)(Math.random() * 90) + 10;

        // Prompt user input
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a two-digit number: ");
        int guess = input.nextInt();

        // Split digits
        int lot_digit1 = lottery / 10;
        int lot_digit2 = lottery % 10;

        int guessDigit1 = guess / 10;
        int guessDigit2 = guess % 10;

        System.out.println("Lottery number: " + lottery);

        // Determine the result
        if (guess == lottery) {
            System.out.println("Exact match: you win $10,000");
        } else if ((guessDigit1 == lot_digit2 && guessDigit2 == lot_digit1)) {
            System.out.println("Match all digits: you win $3,000");
        } else if (guessDigit1 == lot_digit1 || guessDigit1 == lot_digit2 ||
                   guessDigit2 == lot_digit1 || guessDigit2 == lot_digit2) {
            System.out.println("Match one digit: you win $1,000");
        } else {
            System.out.println("Sorry, your entered number doesn't match with lottery number.");
        }

        input.close();
    }
}



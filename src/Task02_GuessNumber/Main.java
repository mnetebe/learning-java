package Task02_GuessNumber;
import java.util.Scanner;

public class Main {
    void main() {
        int secretNumber = 15;
        Scanner scanner = new Scanner(System.in);
        boolean win = false;
        while(!win) {
            int number = scanner.nextInt();
            if (secretNumber == number) {
                System.out.println("Ты угадал!");
                win = true;
            }
            else if (secretNumber > number) System.out.println("Слишком мало!");
            else System.out.println("Слишком много!");
        }
    }
}

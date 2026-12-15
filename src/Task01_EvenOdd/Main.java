package Task01_EvenOdd;

import java.util.Scanner;

public class Main {
    void main() {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        if ( number % 2 == 0 && number != 0){
            System.out.println("Число: " + number + " четное");
        } else if ( number == 0 ) System.out.println("Это ноль");
        else  System.out.println("Число: " + number + " нечетное");
    }
}

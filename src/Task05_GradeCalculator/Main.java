package Task05_GradeCalculator;

import java.util.Scanner;

public class Main {
    void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Напишите 3 оценки: ");
        int grade1 = scanner.nextInt();
        int grade2 = scanner.nextInt();
        int grade3 = scanner.nextInt();
        double average = getAverage(grade1, grade2, grade3);
        boolean isPass = isPassed(average);
        showResult(average, isPass);

    }
    public static double getAverage(int grade1, int grade2, int grade3){
        double average = (grade1 + grade2 + grade3) / 3.0;
        return average;
    }
    public static boolean isPassed(double average){
        if(average >= 3.0) return true;
        else return false;
    }
    public static void showResult(double average, boolean isPass){
        System.out.println("Средняя общая оценка: " + average);
        if (isPass) System.out.println("Экзамен сдан");
        else System.out.println("Экзамен не сдан");
    }
}

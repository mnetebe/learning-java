package Task03_ArrayAnalysis;

public class Main {
    void main() {
        int[] numbers = {4, 12, 7, 23, 8, 15, 2, 10};

        StringBuilder numbersString = new StringBuilder();
        int sum = 0;
        int maxNumber = numbers[0];
        int evenCount = 0;

        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];

            numbersString.append(currentNumber).append(" ");
            sum += currentNumber;

            if (currentNumber > maxNumber) {
                maxNumber = currentNumber;
            }

            if (currentNumber % 2 == 0) {
                evenCount++;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("Все элементы массива: " + numbersString);
        System.out.println("Сумма чисел: " + sum);
        System.out.println("Максимальное число: " + maxNumber);
        System.out.println("Количество чётных чисел: " + evenCount);
        System.out.println("Среднее арифметическое: " + average);
    }

}

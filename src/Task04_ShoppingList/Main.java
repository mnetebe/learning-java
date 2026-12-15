package Task04_ShoppingList;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    void main() {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> shoppingList = new ArrayList<>();
        String menu = "1. Добавить товар\n" +
                "2. Показать список\n" +
                "3. Удалить товар\n" +
                "4. Выход";

        boolean isRunning = true;
        while(isRunning){
            System.out.println(menu);
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    System.out.println("Напишите товар который хотите добавить: ");
                    String nameProductAdd = scanner.nextLine();
                    shoppingList.add(nameProductAdd);
                    System.out.println("Добавлено: " + nameProductAdd);
                    break;
                case 2:
                    System.out.println("Список товаров: ");
                    for(String el : shoppingList){
                        System.out.print(el + " ");
                    }
                    System.out.print("\n");
                    break;
                case 3:
                    System.out.println("Напишите название товара который хотите удалить: ");
                    String nameProductRemove = scanner.nextLine();

                    boolean removed = shoppingList.remove(nameProductRemove);

                    if (removed) {
                        System.out.println("Удалено!");
                    } else {
                        System.out.println("Такого товара нет!");
                    }
                    break;
                case 4:
                    isRunning = false;
                    System.out.println("Выключение, до свидания!");
                    break;
                default:
                    System.out.println("Выберите пункт из меню.");
            }
        }
    }

}

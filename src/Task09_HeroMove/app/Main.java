package Task09_HeroMove.app;

import java.lang.runtime.SwitchBootstraps;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        System.out.println("Введите имя героя: ");
        Scanner scan = new Scanner(System.in);
        Hero player = new Hero(scan.nextLine());
        boolean isRunning = true;
        while(isRunning){
            System.out.println("Выберите пункт\n1 - Выход\n2 - Показать информацию\n3 - Перемещение");
            int choice = scan.nextInt();

            switch (choice){
                case 1:
                    isRunning = false;
                    break;
                case 2:
                    player.showInfo();
                    break;
                case 3:
                    System.out.println("Введите координаты x y");
                    int xMove = scan.nextInt();
                    int yMove = scan.nextInt();
                    player.move(xMove, yMove);

                default:
                    break;
            }
        }
    }
}

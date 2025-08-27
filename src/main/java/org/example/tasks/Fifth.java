package org.example.tasks;

import java.util.Scanner;

public class Fifth {
    public static void Start() {
        System.out.println("5. Ввод пароля и угадываение его.");
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите пароль:");
        String correctPassword = sc.nextLine();
        System.out.println("Угадайте пароль:");
        while (true) {
            String password = sc.nextLine();
            if (password.equals(correctPassword)) {
                break;
            }
            System.out.println("Неправильно :(");
        }
        sc.close();
        System.out.println("Правильно :)");
    }
}

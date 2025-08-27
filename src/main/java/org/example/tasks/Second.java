package org.example.tasks;

import java.util.Scanner;

public class Second {
    public static void Start() {
        System.out.println("2. Программа выводит большее из двух чисел.");
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите первое число: ");
        int num1 = sc.nextInt();
        System.out.println("Введите второе число: ");
        int num2 = sc.nextInt();
        System.out.printf("Большее число: %d", Math.max(num1, num2));
        sc.close();
    }
}

package org.example;

import org.example.tasks.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("1. Макс. и мин. значения примитивов");
        System.out.println("2. Сравнение чисел");
        System.out.println("3. Простые числа");
        System.out.println("4. Корзина");
        System.out.println("5. Пароль");
        System.out.println("Введите номер от 1 до 5, чтобы запустить программу:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        switch (num) {
            case 1 -> First.Start();
            case 2 -> Second.Start();
            case 3 -> Third.Start();
            case 4 -> Fourth.Start();
            case 5 -> Fifth.Start();
            default -> System.out.println("Некорректное значение.");
        }
        sc.close();
    }
}

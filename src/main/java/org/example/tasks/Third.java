package org.example.tasks;

import java.util.ArrayList;
import java.util.Scanner;

public class Third {
    public static void Start() {
        System.out.println("3. Выводит все простые числа в указанном промежутке.");
        Scanner sc = new Scanner(System.in);
        System.out.println("Начало: ");
        int start = sc.nextInt();
        System.out.println("Конец: ");
        int end = sc.nextInt();
        sc.close();

        printPrimeNumbersInRange(start, end);
    }

    public static void printPrimeNumbersInRange(int start, int end) {
        ArrayList<Integer> primeNumbers = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                primeNumbers.add(i);
            }
        }
        if (primeNumbers.isEmpty()) {
            System.out.println("Нет простых чисел в промежутке.");
        } else {
            primeNumbers.forEach(System.out::println);
        }
    }
}

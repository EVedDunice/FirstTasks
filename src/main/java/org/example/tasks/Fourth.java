package org.example.tasks;

import java.util.ArrayList;
import java.util.Scanner;

public class Fourth {
    public static void Start() {
        System.out.println("4. Корзина, в которую можно добавить продукты.");
        System.out.println("Вводите название продуктов, чтобы добавить их в корзину");
        System.out.println("Или X, чтобы закончить и вывести список продуктов из коризны:");
        ArrayList<String> cart = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        while (true) {
            String product = sc.next();
            if ("X".equalsIgnoreCase(product)) {
                break;
            }
            cart.add(product);
        }
        System.out.println("\nПродукты в корзине:");
        cart.forEach(System.out::println);
    }
}

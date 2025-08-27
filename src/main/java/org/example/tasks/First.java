package org.example.tasks;

public class First {
    public static void Start() {
        System.out.println("1. Программа выводит минимальные и максимальные значения примитивов.");
        System.out.printf("Boolean: %b / %b\n", true, false);
        System.out.printf("Byte: %d / %d\n", Byte.MAX_VALUE, Byte.MIN_VALUE);
        System.out.printf("Short: %d / %d\n", Short.MAX_VALUE, Short.MIN_VALUE);
        System.out.printf("Integer: %d / %d\n", Integer.MAX_VALUE, Integer.MAX_VALUE);
        System.out.printf("Long: %d / %d\n", Long.MAX_VALUE, Long.MIN_VALUE);
        System.out.printf("Float: %f / %f\n", Float.MAX_VALUE, Float.MIN_VALUE);
        System.out.printf("Double: %f / %f\n", Double.MAX_VALUE, Double.MIN_VALUE);
    }
}

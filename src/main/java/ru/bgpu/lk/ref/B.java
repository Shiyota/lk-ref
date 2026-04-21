package ru.bgpu.lk.ref;

import java.util.Arrays;

/**
 * Тестовый класс для демонстрации работы Reflection API
 * с различными типами данных.
 */
public class B {
    
    // Целые числа
    @AppConfig("0")
    public static int intValue;
    
    @AppConfig("0")
    public static Integer integerValue;
    
    @AppConfig("0")
    public static long longValue;
    
    @AppConfig("0")
    public static short shortValue;
    
    @AppConfig("0")
    public static byte byteValue;
    
    // Вещественные числа
    @AppConfig("0.0")
    public static double doubleValue;
    
    @AppConfig("0.0")
    public static Double doubleObjectValue;
    
    @AppConfig("0.0")
    public static float floatValue;
    
    // Логический тип
    @AppConfig("false")
    public static boolean booleanValue;
    
    @AppConfig("false")
    public static Boolean booleanObjectValue;
    
    // Массивы
    @AppConfig("")
    public static int[] intArray;
    
    @AppConfig("")
    public static double[] doubleArray;
    
    @AppConfig("")
    public static String[] stringArray;
    
    @AppConfig("")
    public static boolean[] booleanArray;
    
    /**
     * Выводит все значения полей на экран
     */
    public static void printAll() {
        System.out.println("\n=== Тестовый класс B ===");
        System.out.println("intValue = " + intValue);
        System.out.println("integerValue = " + integerValue);
        System.out.println("longValue = " + longValue);
        System.out.println("shortValue = " + shortValue);
        System.out.println("byteValue = " + byteValue);
        System.out.println("doubleValue = " + doubleValue);
        System.out.println("doubleObjectValue = " + doubleObjectValue);
        System.out.println("floatValue = " + floatValue);
        System.out.println("booleanValue = " + booleanValue);
        System.out.println("booleanObjectValue = " + booleanObjectValue);
        System.out.println("intArray = " + Arrays.toString(intArray));
        System.out.println("doubleArray = " + Arrays.toString(doubleArray));
        System.out.println("stringArray = " + Arrays.toString(stringArray));
        System.out.println("booleanArray = " + Arrays.toString(booleanArray));
        System.out.println("========================\n");
    }
}
package ru.bgpu.lk.ref;

public class Main {
    
    public static void main(String[] args) {
        // Оригинальная демонстрация с классом A
        A a = new A();
        System.out.println("a = " + a);
        
        A newA = new A();
        System.out.println("new A = " + newA);
        
        // Тестирование новых типов с классом B
        System.out.println("\n=== Инициализация класса B из config.properties ===");
        AppConfigWorker.init("ru.bgpu.lk.ref", "config.properties");
        B.printAll();
    }
}
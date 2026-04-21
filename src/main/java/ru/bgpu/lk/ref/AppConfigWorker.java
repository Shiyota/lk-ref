package ru.bgpu.lk.ref;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ClasspathHelper;
import org.reflections.util.ConfigurationBuilder;

/**
 * Класс AppConfigWorker отвечает за инициализацию полей, помеченных аннотацией @AppConfig,
 * значениями из конфигурационного файла с использованием Reflection API.
 * 
 * Основной метод init выполняет следующие шаги:
 * 1. Сканирует указанный пакет для поиска полей с аннотацией @AppConfig.
 * 2. Загружает свойства из конфигурационного файла.
 * 3. Для каждого найденного поля устанавливает значение из свойств или значение по умолчанию из аннотации.
 * 4. Использует Reflection API для доступа к приватным статическим полям и изменения их значений.
 * 5. Поддерживает различные типы данных: целые, вещественные, логические, массивы.
 */
public class AppConfigWorker {
    
    /**
     * Инициализирует все поля с аннотацией @AppConfig в указанном пакете.
     * 
     * @param packageName имя пакета для сканирования (например, "ru.bgpu.lk.ref")
     * @param propFile путь к файлу свойств (например, "config.properties")
     */
    public static void init(String packageName, String propFile) {
        try {
            // Создаем конфигурацию для сканирования классов в указанном пакете
            Reflections reflections = new Reflections(new ConfigurationBuilder()
                    .setUrls(ClasspathHelper.forPackage(packageName))
                    .setScanners(Scanners.FieldsAnnotated)
            );
            
            // Загружаем свойства из конфигурационного файла
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(propFile)));
            
            // Получаем все поля с аннотацией @AppConfig и обрабатываем каждое
            reflections.getFieldsAnnotatedWith(AppConfig.class).forEach( field -> {
               
                // Получаем значение из свойств или используем значение по умолчанию из аннотации
                String stringValue = properties.getProperty(
                        field.getName(),
                        field.getAnnotation(AppConfig.class).value()
                );
                try {
                    // Разрешаем доступ к полю (даже если оно private)
                    field.setAccessible(true);
                    // Преобразуем строку в нужный тип и устанавливаем значение
                    Object convertedValue = convertStringToTargetType(stringValue, field.getType());
                    field.set(null, convertedValue);
                    // Возвращаем исходный уровень доступа
                    field.setAccessible(false);
                } catch (IllegalArgumentException | IllegalAccessException ex) {
                    Logger.getLogger(AppConfigWorker.class.getName()).log(Level.SEVERE, null, ex);
                }
            });
        } catch (IllegalArgumentException | IOException ex) {
            Logger.getLogger(AppConfigWorker.class.getName()).log(Level.SEVERE, null, ex);
        }
         
    }
    
    /**
     * Преобразует строковое значение из конфигурационного файла в целевой тип поля.
     * 
     * @param value строковое значение из config.properties
     * @param targetType тип поля (int, double, boolean, массив и т.д.)
     * @return объект нужного типа для установки в поле
     */
    private static Object convertStringToTargetType(String value, Class<?> targetType) {
        // Если значение пустое — возвращаем null
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        
        // Целые числа
        if (targetType == int.class || targetType == Integer.class) {
            return Integer.parseInt(value.trim());
        }
        if (targetType == long.class || targetType == Long.class) {
            return Long.parseLong(value.trim());
        }
        if (targetType == short.class || targetType == Short.class) {
            return Short.parseShort(value.trim());
        }
        if (targetType == byte.class || targetType == Byte.class) {
            return Byte.parseByte(value.trim());
        }
        
        // Вещественные числа
        if (targetType == double.class || targetType == Double.class) {
            return Double.parseDouble(value.trim());
        }
        if (targetType == float.class || targetType == Float.class) {
            return Float.parseFloat(value.trim());
        }
        
        // Логический тип
        if (targetType == boolean.class || targetType == Boolean.class) {
            return Boolean.parseBoolean(value.trim());
        }
        
        // Массивы (например, "1,2,3" -> int[], "a,b,c" -> String[])
        if (targetType.isArray()) {
            return parseArray(value, targetType.getComponentType());
        }
        
        // Если ничего не подошло — возвращаем как строку
        return value;
    }
    
    /**
     * Преобразует строку с разделителями в массив.
     * Пример: "1,2,3" -> int[]{1,2,3}
     * 
     * @param value строка с значениями через запятую
     * @param componentType тип элементов массива (int.class, String.class и т.д.)
     * @return массив нужного типа
     */
    private static Object parseArray(String value, Class<?> componentType) {
        String[] parts = value.split(",");
        Object array = java.lang.reflect.Array.newInstance(componentType, parts.length);
        for (int i = 0; i < parts.length; i++) {
            Object elem = convertStringToTargetType(parts[i].trim(), componentType);
            java.lang.reflect.Array.set(array, i, elem);
        }
        return array;
    }
    
}
package com;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Cat {
    private static String breed = "Мейн-кун"; // порода
    public String name;
    private int age;
    private List<String> friendsName = new ArrayList<>();

    public Cat(String name, int age, List<String> friendsName) {
        this.name = name;
        this.age = age;
        this.friendsName = friendsName;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", friendsName=" + friendsName +
                '}';
    }

    //Нужно написать метод, который будет «обнулять» объект этого класса
    public static void nullifyObject(Object obj) {
        if (obj == null) {
            return;
        }

        Class<?> clazz = obj.getClass();

        try {
            Field[] fields = clazz.getDeclaredFields(); //получаем все поля класса, включая приватные

            for (Field field : fields) {
                field.setAccessible(true); //делаем поле доступным, даже если оно private

                if (Modifier.isStatic(field.getModifiers())) { //пропускаем статические поля (они принадлежат классу, а не объекту)
                    continue;
                }

                Class<?> fieldType = field.getType(); //получим тип поля

                if (!fieldType.isPrimitive()) { //обнулим только ссылочные типы, примитивы не трогаем
                    field.set(obj, null);
                    System.out.println("Поле обнулено: " + field.getName() + " (тип: " + fieldType.getSimpleName() + ")"); //поле + тип поля
                } else {
                    System.out.println("Пропущено примитивное поле: " + field.getName() + " (тип: " + fieldType.getSimpleName() + ")");
                }
            }

        } catch (IllegalAccessException e) {
            System.err.println("Ошибка доступа к полю: " + e.getMessage());
        } catch (SecurityException e) {
            System.err.println("Ошибка безопасности: " + e.getMessage());
        }
    }

    //обнуления статических полей
    public static void nullifyStaticFields(Class<?> clazz) {
        try {
            Field[] fields = clazz.getDeclaredFields();

            for (Field field : fields) {
                if (Modifier.isStatic(field.getModifiers())) {
                    field.setAccessible(true);

                    if (!field.getType().isPrimitive()) {
                        field.set(null, null);
                        System.out.println("Обнулено статическое поле: " + field.getName());
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Ошибка при обнулении статических полей: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Cat cat = new Cat("Барсик", 4, new ArrayList<>(Arrays.asList("Антон", "Борис", "Олег")));

        System.out.println("До обнуления:");
        System.out.println("Статическое поле breed: " + Cat.breed); //private static String breed = "Мейн-кун"
        System.out.println("Объект cat: " + cat);

        // Обнуляем поля объекта
        nullifyObject(cat);
        /*
        if (Modifier.isStatic(field.getModifiers())) { //пропускаем статические поля (они принадлежат классу, а не объекту)
                    continue;
                }

                Class<?> fieldType = field.getType(); //получим тип поля

                if (!fieldType.isPrimitive()) { //обнулим только ссылочные типы, примитивы не трогаем
                    field.set(obj, null);
                    System.out.println("Поле обнулено: " + field.getName() + " (тип: " + fieldType.getSimpleName() + ")"); //поле + тип поля
                } else {
                    System.out.println("Пропущено примитивное поле: " + field.getName() + " (тип: " + fieldType.getSimpleName() + ")");
                }
        */

        System.out.println("\nРезультат, после обнуления:");
        System.out.println("Статическое поле breed: " + Cat.breed); // осталось без изменений
        System.out.println("Объект cat: " + cat);

        // Обнуляем статические поля
        nullifyStaticFields(Cat.class);
        System.out.println("\nПосле обнуления статических полей:");
        System.out.println("Статическое поле breed: " + Cat.breed);

    }
}
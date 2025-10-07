package com;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Dog {
    private String name;
    private int age;
    private String breed;
    private List<String> toys;
    private static String species = "Шарпей";

    public Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.toys = new ArrayList<>(Arrays.asList("Шарик", "Шурик", "Дружок"));
    }

    @Override
    public String toString() {
        return "Dog{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", breed='" + breed + '\'' +
                ", toys=" + toys +
                ", species=" + species +
                '}';
    }
}
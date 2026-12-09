package com.lab2;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {

    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        // a. створюємо екземпляр Person
        Person person1 = new Person("Бондаренко", "Олег", 19);
        System.out.println("a) Створений об'єкт:");
        System.out.println(person1);
        System.out.println("hashCode = " + person1.hashCode());

        // b. конвертуємо в JSON
        String json = gson.toJson(person1);
        System.out.println("\nb) Об'єкт у JSON:");
        System.out.println(json);

        // c. конвертуємо назад в об'єкт
        Person person2 = gson.fromJson(json, Person.class);
        System.out.println("\nc) Об'єкт, отриманий з JSON:");
        System.out.println(person2);
        System.out.println("hashCode = " + person2.hashCode());

        // d. перевіряємо equals-ом початковий і одержаний об'єкти
        System.out.println("\nd) Порівняння:");
        System.out.println("person1 == person2      -> " + (person1 == person2));
        System.out.println("person1.equals(person2) -> " + person1.equals(person2));
        System.out.println("хеш-коди однакові       -> " + (person1.hashCode() == person2.hashCode()));

        // додатково: змінимо вік у другого об'єкта
        person2.setAge(20);
        System.out.println("\nПісля person2.setAge(20):");
        System.out.println("person2 = " + person2);
        System.out.println("person1.equals(person2) -> " + person1.equals(person2));
        System.out.println("person1.equals(null)    -> " + person1.equals(null));
    }
}

package com.lab2;

import java.util.Objects;

public class Person {

    private String lastName;   // прізвище
    private String firstName;  // ім'я
    private int age;           // вік

    // порожній конструктор, щоб Gson міг створити об'єкт
    public Person() {
    }

    public Person(String lastName, String firstName, int age) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.age = age;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        // той самий об'єкт
        if (this == obj) {
            return true;
        }
        // null або інший клас
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Person other = (Person) obj;
        // порівнюємо всі поля, рядки через Objects.equals бо можуть бути null
        return age == other.age
                && Objects.equals(lastName, other.lastName)
                && Objects.equals(firstName, other.firstName);
    }

    @Override
    public int hashCode() {
        // ті самі поля що і в equals
        return Objects.hash(lastName, firstName, age);
    }

    @Override
    public String toString() {
        return "Person [lastName=" + lastName + ", firstName=" + firstName + ", age=" + age + "]";
    }
}

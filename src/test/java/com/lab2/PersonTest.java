package com.lab2;

import com.google.gson.Gson;
import nl.jqno.equalsverifier.EqualsVerifier;
import nl.jqno.equalsverifier.Warning;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PersonTest {

    @BeforeAll
    static void setUp() {
        // EqualsVerifier використовує ByteBuddy, а він ще не знає нову версію Java (27),
        // тому вмикаємо експериментальну підтримку нових версій
        System.setProperty("net.bytebuddy.experimental", "true");
    }

    @Test
    void equalsContract() {
        // поля не final (є сетери) і в equals використовується getClass()
        EqualsVerifier.forClass(Person.class)
                .usingGetClass()
                .suppress(Warning.NONFINAL_FIELDS)
                .verify();
    }

    @Test
    void equalsAfterJson() {
        Gson gson = new Gson();
        Person p1 = new Person("Петренко", "Іван", 20);

        String json = gson.toJson(p1);
        Person p2 = gson.fromJson(json, Person.class);

        assertNotSame(p1, p2);
        assertEquals(p1, p2);
        assertEquals(p1.hashCode(), p2.hashCode());
    }

    @Test
    void notEqualsWhenFieldDiffers() {
        Person p1 = new Person("Петренко", "Іван", 20);
        Person p2 = new Person("Петренко", "Іван", 21);
        Person p3 = new Person("Петренко", "Петро", 20);

        assertNotEquals(p1, p2);
        assertNotEquals(p1, p3);
        assertNotEquals(p1, null);
        assertNotEquals(p1, "Петренко Іван");
    }
}

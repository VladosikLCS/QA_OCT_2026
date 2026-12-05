


package org.prog.session9;

import org.prog.demo.Phone;

public class MoreCollections {

    public static void main(String[] args) {

        // Создаём телефоны
        Phone samsung = new Phone();
        samsung.color = "Black";
        samsung.model = "Samsung";

        Phone iPhone = new Phone();
        iPhone.color = "White";
        iPhone.model = "iPhone";

        // Добавляем контакты непосредственно в телефоны
        samsung.addContact(new Contact("Bob", "123456789"));
        samsung.addContact(new Contact("Alice", "987654321"));

        iPhone.addContact(new Contact("John", "555555555"));

        // Проверяем поиск номера по имени
        System.out.println("Bob's number: "
                + samsung.getPhoneNumberByName("Bob"));

        // Проверяем поиск имени по номеру
        System.out.println("Contact name: "
                + samsung.getContactNameByNumber("987654321"));

        // Проверяем другой телефон
        System.out.println("John's number: "
                + iPhone.getPhoneNumberByName("John"));

        // Проверяем отсутствие контакта
        System.out.println("Unknown contact: "
                + samsung.getPhoneNumberByName("Mike"));

        // Проверяем отсутствие номера
        System.out.println("Unknown number: "
                + samsung.getContactNameByNumber("111111111"));
    }
}



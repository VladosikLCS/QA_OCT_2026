
package org.prog.session9;

import org.prog.demo.Phone;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MoreCollections {

    private Map<Phone, Set<Contact>> phones = new HashMap<>();

    // Добавление контакта к конкретному телефону
    public void addContact(Phone phone, Contact contact) {
        phones.putIfAbsent(phone, new HashSet<>());
        phones.get(phone).add(contact);
    }

    // Поиск номера по имени контакта
    public String getPhoneNumberByName(String name) {
        for (Set<Contact> contacts : phones.values()) {
            for (Contact contact : contacts) {
                if (contact.getName().equals(name)) {
                    return contact.getPhoneNumber();
                }
            }
        }
        return null;
    }

    // Поиск имени по номеру телефона
    public String getContactNameByNumber(String number) {
        for (Set<Contact> contacts : phones.values()) {
            for (Contact contact : contacts) {
                if (contact.getPhoneNumber().equals(number)) {
                    return contact.getName();
                }
            }
        }
        return null;
    }

    public static void main(String[] args) {

        MoreCollections collection = new MoreCollections();

        // Создаём телефоны
        Phone samsung = new Phone();
        samsung.color = "Black";
        samsung.model = "Samsung";

        Phone iPhone = new Phone();
        iPhone.color = "White";
        iPhone.model = "iPhone";

        // Добавляем контакты к телефонам
        collection.addContact(samsung, new Contact("Bob", "123456789"));
        collection.addContact(samsung, new Contact("Alice", "987654321"));
        collection.addContact(iPhone, new Contact("John", "555555555"));

        // Проверяем поиск номера по имени
        System.out.println("Bob's number: "
                + collection.getPhoneNumberByName("Bob"));

        // Проверяем поиск имени по номеру
        System.out.println("Contact name: "
                + collection.getContactNameByNumber("987654321"));

        // Проверяем несуществующий контакт
        System.out.println("Unknown contact: "
                + collection.getPhoneNumberByName("Mike"));

        // Проверяем несуществующий номер
        System.out.println("Unknown number: "
                + collection.getContactNameByNumber("111111111"));
    }
}


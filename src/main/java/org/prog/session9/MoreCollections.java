
package org.prog.session9;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class MoreCollections {

    private Map<String, Set<Contact>> phones = new HashMap<>();

    // Добавление контакта к конкретному телефону
    public void addContact(String phoneName, Contact contact) {
        phones.putIfAbsent(phoneName, new HashSet<>());
        phones.get(phoneName).add(contact);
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

        collection.addContact("Samsung", new Contact("Bob", "123456789"));
        collection.addContact("Samsung", new Contact("Alice", "987654321"));

        collection.addContact("iPhone", new Contact("John", "555555555"));

        System.out.println(collection.getPhoneNumberByName("Bob"));

        System.out.println(collection.getContactNameByNumber("987654321"));
    }
}


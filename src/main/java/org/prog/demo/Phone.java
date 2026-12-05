
package org.prog.demo;

import org.prog.session9.Contact;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Phone {

    public String color;
    public String model;

    // Каждый телефон хранит собственные контакты
    private Set<Contact> contacts = new HashSet<>();

    // Добавление контакта
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    // Поиск номера по имени
    public String getPhoneNumberByName(String name) {
        for (Contact contact : contacts) {
            if (contact.getName().equals(name)) {
                return contact.getPhoneNumber();
            }
        }
        return null;
    }

    // Поиск имени по номеру
    public String getContactNameByNumber(String number) {
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().equals(number)) {
                return contact.getName();
            }
        }
        return null;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Phone)) {
            return false;
        }

        Phone other = (Phone) obj;

        return Objects.equals(color, other.color)
                && Objects.equals(model, other.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, model);
    }
}

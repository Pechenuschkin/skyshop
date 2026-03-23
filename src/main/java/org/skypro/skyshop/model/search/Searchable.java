package org.skypro.skyshop.model.search;

import java.util.UUID;

// Создаём интерфейс Searchable.
public interface Searchable {

    // Создаём метод получения термина поиска.
    String searchTerm();

    // Создаём метод получения типа контента.
    String getOfTypeContent();

    // Создаём метод получения имени объекта.
    String getOfNameObject();

    // Создаём метод, который возвращает UUID.
    UUID getId();

    default String getStringRepresentation() {
        return "имя объекта —" + getOfNameObject() + ":" + "тип объекта -" + getOfTypeContent();
    }
}
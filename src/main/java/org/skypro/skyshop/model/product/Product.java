package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

// Создаём класс товара Product
public abstract class Product implements Searchable {

    // Объявляем переменные.
    private final String stationery;
    private final UUID id;

    // Добавили в конструктор проверку по условиям.
    // Создаём конструктор.
    public Product(String stationery, UUID id) {
        this.stationery = stationery;
        this.id = id;
        if (stationery == null || stationery.isBlank()) {
            throw new IllegalArgumentException("Неправильное название продукта");
        }
    }

    // Создаём геттеры.
    public String getStationery() {
        return stationery;
    }

    public abstract int getCost();

    public UUID getId() {
        return id;
    }

    // Переопределение equals.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Product product = (Product) o;
        return Objects.equals(stationery, product.stationery);
    }

    // Переопределение hashCode.
    @Override
    public int hashCode() {
        return Objects.hash(stationery);
    }

    // Добавляем метод isSpecial.
    public abstract boolean isSpecial();

    // Переопределяем метод searchTerm
    @JsonIgnore
    @Override
    public String searchTerm() {
        return stationery;
    }

    // Переопределяем метод getOfTypeContent
    @JsonIgnore
    @Override
    public String getOfTypeContent() {
        return "PRODUCT";
    }

    // Переопределяем метод getOfNameObject
    @JsonIgnore
    @Override
    public String getOfNameObject() {
        return stationery;
    }


}

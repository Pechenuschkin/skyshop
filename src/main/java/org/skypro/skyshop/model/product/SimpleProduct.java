package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {

    // Создаём поле цены.
    private final int cost;

    // Добавили в конструктор проверку по условиям.
    // Создаём конструктор.
    public SimpleProduct(String stationery, int cost, UUID id) {
        super(stationery, id);
        this.cost = cost;
        if (cost <= 0) {
            throw new IllegalArgumentException("Некорректно указана цена");
        }
    }

    // Создаём геттер.
    public int getCost() {
        return cost;
    }

    // Переопределяем метод toString.
    @Override
    public String toString() {
        return "имя продукта-" + getStationery() + ": " + "стоимость-" + getCost();
    }

    // Переопределяем метод isSpecial.
    @Override
    public boolean isSpecial() {
        return false;
    }
}

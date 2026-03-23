package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {

    // Создаём поле с константой.
    private static final int FIX_PRICE = 50;

    // Создаём конструктор.
    public FixPriceProduct(String stationery, UUID id) {
        super(stationery, id);
    }

    // Создаём геттер.
    public int getCost() {
        return FIX_PRICE;
    }

    // Переопределяем метод toString.
    @Override
    public String toString() {
        return "имя продукта c фиксированной ценой-" + getStationery() + ":" + "Фиксированная цена-" + getCost();
    }

    // Переопределяем метод isSpecial.
    @Override
    public boolean isSpecial() {
        return true;
    }
}

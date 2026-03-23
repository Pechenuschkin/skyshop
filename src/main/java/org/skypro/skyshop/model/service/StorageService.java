package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {

    // Создаём хранилища.
    private final Map<UUID, Product> productMap;
    private final Map<UUID, Article> articleMap;


    public StorageService(Map<UUID, Product> productMap, Map<UUID, Article> articleMap) {
        this.productMap = new HashMap<>();
        this.articleMap = new HashMap<>();
        initTestData();
    }

    private void initTestData() {

        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        UUID id3 = UUID.randomUUID();
        UUID id4 = UUID.randomUUID();
        UUID id5 = UUID.randomUUID();
        UUID id6 = UUID.randomUUID();
        UUID id7 = UUID.randomUUID();
        UUID id8 = UUID.randomUUID();
        UUID id9 = UUID.randomUUID();

        // Создаём продукты.
        Product pencil = new SimpleProduct("Карандаш", 55, id1);
        Product aPen = new DiscountedProduct("Ручка", 75, 10, id2);
        Product feltTipPen = new SimpleProduct("Фломастер", 105, id3);
        Product copybook = new FixPriceProduct("Тетрадь", id4);
        Product notepad = new SimpleProduct("Блокнот", 87, id5);
        Product bag = new SimpleProduct("Сумка", 15, id6);

        // Создаём объекты типа Article.
        Article article1 = new Article("Шариковоя ручка",
                "В обычной шариковой ручке достаточно чернил," +
                        " чтобы провести линию в несколько километров длиной.", id7);
        Article article3 = new Article("Первый степлер",
                "Самый первый степлер был ручной работы и изготовлен в XVIII веке", id8);
        Article article2 = new Article("Первые ножницы",
                "Ножницы были изобретены 3-4 тыс. лет назад", id9);


        // Заполняем Map.
        productMap.put(pencil.getId(), pencil);
        productMap.put(aPen.getId(), aPen);
        productMap.put(feltTipPen.getId(), feltTipPen);
        productMap.put(copybook.getId(), copybook);
        productMap.put(notepad.getId(), notepad);
        productMap.put(bag.getId(), bag);

        articleMap.put(article1.getId(), article1);
        articleMap.put(article2.getId(), article2);
        articleMap.put(article3.getId(), article3);
    }

    // Метод возвращающий коллекцию всех продуктов.
    public Collection<Product> getAllProducts() {
        return productMap.values();
    }

    // Метод возвращающий коллекцию всех статей.
    public Collection<Article> getAllArticles() {
        return articleMap.values();
    }

    // Метод, который объединяет все статьи и продукты в одну коллекцию.
    public Collection<Searchable> getAllSearchable() {
        Collection<Searchable> allSearchableResults = new ArrayList<>();
        allSearchableResults.addAll(getAllProducts());
        allSearchableResults.addAll(getAllArticles());
        return allSearchableResults;
    }
}

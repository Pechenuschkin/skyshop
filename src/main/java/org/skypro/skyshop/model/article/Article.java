package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {

    // Создаём поля класса.
    private final String articleTitle;
    private final String textArticle;
    private final UUID id;

    // Создаём конструктор.
    public Article(String articleTitle, String textArticle, UUID id) {
        this.articleTitle = articleTitle;
        this.textArticle = textArticle;
        this.id = id;
    }

    // Создаём геттеры.
    public String getArticleTitle() {
        return articleTitle;
    }

    public String getTextArticle() {
        return textArticle;
    }

    public UUID getId() {
        return id;
    }

    // Переопределяем метод toString.
    @Override
    public String toString() {
        return getArticleTitle() + ":" + "\n" + getTextArticle();
    }

    // Переопределяем метод searchTerm
    @JsonIgnore
    @Override
    public String searchTerm() {
        return articleTitle;
    }

    // Переопределяем метод getOfTypeContent
    @JsonIgnore
    @Override
    public String getOfTypeContent() {
        return "ARTICLE";
    }

    // Переопределяем метод getOfNameObject
    @JsonIgnore
    @Override
    public String getOfNameObject() {
        return articleTitle;
    }

    // Переопределение equals.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(articleTitle, article.articleTitle);
    }

    // Переопределение hashCode.
    @Override
    public int hashCode() {
        return Objects.hash(articleTitle);
    }
}

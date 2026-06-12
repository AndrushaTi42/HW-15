package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public final class Article implements Searchable {
    private final String name;
    private final String text;
    private final UUID id;

    @Override
    public UUID getId() {
        return id;
    }

    public Article(UUID id, String name, String text) {
        this.name = name;
        this.text = text;
        this.id = id;
    }

    @Override
    public String toString() {
        return name + System.lineSeparator() + text;
    }

    /**
     * возврат названия и текста статьи
     *
     * @return
     */
    @Override
    @JsonIgnore
    public String getSearchTerm() {
        return this.toString();
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * тип товара
     *
     * @return
     */
    @JsonIgnore
    @Override
    public String getContentType() {
        return "ARTICLE";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Searchable)) return false;
        Searchable that = (Searchable) o;
        return Objects.equals(this.getName(), that.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getName());
    }
}


package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    private final String name;
    private final UUID id;

    public Product( UUID id, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Отсутствует именование продукта.");
        }
        this.name = name;
        this.id = id;
    }

    @Override
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract int getPrice();

    public abstract boolean isSpecial();

    /**
     * возврат имени товара
     *
     * @return
     */
    @JsonIgnore
    @Override
    public String getSearchTerm() {
        return name;
    }

    /**
     * возврат типа товара
     *
     * @return
     */
    @JsonIgnore
    @Override
    public String getContentType() {
        return "PRODUCT";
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

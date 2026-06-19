package org.skypro.skyshop.service;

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
    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        addTestData();
    }

    /**
     * Возвращает коллекцию всех продуктов
     */
    public Collection<Product> getAllProducts() {
        return products.values();
    }

    /**
     * Возвращает коллекцию всех статей
     */
    public Collection<Article> getAllArticles() {
        return articles.values();
    }

    /**
     * Приватный метод для заполнения хранилища тестовыми данными
     */
    private void addTestData() {
        // 1. Генерируем UUID и создаем первый товар
        UUID eggId = UUID.randomUUID();
        Product egg = new FixPriceProduct(eggId, "Egg");
        products.put(eggId, egg); // Ключ — UUID, значение — сам товар

        // 2. Второй товар (SimpleProduct)
        UUID milkId = UUID.randomUUID();
        Product milk = new SimpleProduct(milkId, "Milk", 140);
        products.put(milkId, milk);

        // 3. Третий товар (DiscountedProduct)
        UUID meatId = UUID.randomUUID();
        Product meat = new DiscountedProduct(meatId, "Meat", 550, 15);
        products.put(meatId, meat);

        // 4. Четвертый товар
        UUID butterId = UUID.randomUUID();
        Product butter = new FixPriceProduct(butterId, "Butter");
        products.put(butterId, butter);

        // 5. Пятый товар
        UUID waterId = UUID.randomUUID();
        Product water = new SimpleProduct(waterId, "Water", 55);
        products.put(waterId, water);

        // 6. Генерируем UUID и создаем статью
        UUID articleId = UUID.randomUUID();
        Article articleOfButter = new Article(articleId, "Алтайские хлеба",
                "Наш хлеб мы выпекаем самостоятельно, потому он всегда свежий. " +
                        "После 20:00 скидка на хлебобулочную продукцию 35%");
        articles.put(articleId, articleOfButter);
    }

    /**
     * Объединяет все продукты и статьи в одну общую коллекцию Searchable
     */
    public Collection<Searchable> getAllSearchable() {
        Collection<Searchable> all = new ArrayList<>();
        all.addAll(this.products.values()); // Добавляем все товары
        all.addAll(this.articles.values()); // Добавляем все статьи
        return all;
    }

    /**
     * получает продукт по
     * id
     * и возвращает
     * Optional<Product>
     *
     * @param id
     * @return
     */
    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }
}

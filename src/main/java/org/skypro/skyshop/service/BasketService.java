package org.skypro.skyshop.service;

import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
//import java.util.Optional;


@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    /**
     * добавление продукта в корзину с проверкой на наличие товара в StorageService
     *
     * @param id
     */
    public void addProduct(UUID id) {
//        Optional<Product> productOptional = storageService.getProductById(id);
//        if (!productOptional.isPresent()) {
//            throw new IllegalArgumentException("Продукт с ID " + id + " не найден");
//        }
//        productBasket.addProduct(id);
        storageService.getProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Продукт с ID " + id + " не найден"));
        productBasket.addProduct(id);
    }

    /**
     * возвращает корзину пользователя
     *
     * @return
     */
    public UserBasket getUserBasket() {
        List<BasketItem> items = productBasket.getProduct().entrySet().stream()
                .map(entry -> {
                    UUID id = entry.getKey();
                    int count = entry.getValue();
                    Product product = storageService.getProductById(id).get();
                    return new BasketItem(product, count);
                })
                .toList();
        return new UserBasket(items);
    }
}

package org.skypro.skyshop.model.basket;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
@SessionScope
public class ProductBasket {


    private final Map<UUID, Integer> basket = new HashMap();

    /**
     * Метод добавления продукта в корзину
     *
     * @param id
     */
    public void addProduct(UUID id) {
//        if (basket.containsKey(id)) {
//            basket.put(id, basket.get(id)+1);
//        } else {
//            basket.put(id, 1);
//        }
        basket.merge(id, 1, Integer::sum);
    }

    /**
     * получения всех продуктов, которые сейчас есть в корзине
     *
     * @return
     */
    public Map<UUID, Integer> getProduct() {
        return Collections.unmodifiableMap(basket);
    }
}

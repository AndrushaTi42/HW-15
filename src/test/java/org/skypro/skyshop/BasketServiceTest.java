package org.skypro.skyshop;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasketServiceTest {

    @Mock
    private StorageService storageService;

    @Mock
    private ProductBasket productBasket;

    @InjectMocks
    private BasketService basketService;

    private UUID validId;
    private UUID invalidId;
    private Product product;

    @BeforeEach
    void setUp() {
        validId = UUID.randomUUID();
        invalidId = UUID.randomUUID();
        product = new SimpleProduct(validId, "TestProduct", 200);
    }


    /**
     * Добавление несуществующего товара
     */
    @Test
    void shouldThrowExceptionWhenAddingNonExistentProduct() {
        when(storageService.getProductById(invalidId)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> basketService.addProduct(invalidId));
    }

    /**
     * Добавление существующего товара
     */
    @Test
    void shouldCallAddProductOnBasketWhenProductExists() {
        when(storageService.getProductById(validId)).thenReturn(Optional.of(product));

        basketService.addProduct(validId);

        verify(productBasket, times(1)).addProduct(validId);
    }

    /**
     * Метод
     * getUserBacket
     * возвращает пустую корзину, если
     * ProductBasket
     * пуст.
     */
    @Test
    void shouldReturnEmptyUserBasketWhenProductBasketIsEmpty() {
        when(productBasket.getProduct()).thenReturn(Collections.emptyMap());

        UserBasket userBasket = basketService.getUserBasket();

        assertThat(userBasket.getItems()).isEmpty();
        assertThat(userBasket.getTotal()).isZero();
    }

    /**
     * Метод
     * getUserBasket
     * возвращает подходящую корзину, если в
     * ProductBasket
     * есть товары.
     */
    @Test
    void shouldReturnCorrectUserBasketWhenProductBasketHasItems() {
        int quantity = 3;
        Map<UUID, Integer> basketMap = Map.of(validId, quantity);

        when(productBasket.getProduct()).thenReturn(basketMap);

        when(storageService.getProductById(validId)).thenReturn(Optional.of(product));

        UserBasket userBasket = basketService.getUserBasket();

        assertThat(userBasket.getItems()).hasSize(1);
        assertThat(userBasket.getTotal()).isEqualTo(600);
    }

    /**
     * Проверяем, что передача null приводит к ошибке
     */
    @Test
    void shouldThrowExceptionWhenProductIdIsNull() {
        assertThrows(IllegalArgumentException.class, () -> basketService.addProduct(null));
    }
}


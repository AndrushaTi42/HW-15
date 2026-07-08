package org.skypro.skyshop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SearchServiceTest {
    @Mock
    private StorageService storageService;
    @InjectMocks
    private SearchService searchService;

    private Product milk;
    private Article breadArticle;

    @BeforeEach
    void setUp() {
        milk = new SimpleProduct(UUID.randomUUID(), "Milk", 140);
        breadArticle = new Article(UUID.randomUUID(), "Алтайские хлеба", "Свежий хлеб");
    }

    /**
     * Поиск в случае отсутствия объектов
     */
    @Test
    void shouldReturnEmptyCollectionWhenStorageIsEmpty() {
        when(storageService.getAllSearchable()).thenReturn(List.of());
        Collection<SearchResult> results = searchService.search("Milk");
        assertThat(results).isEmpty();
    }

    /**
     * Поиск в случае, если объекты есть, но нет подходящего
     */
    @Test
    void shouldReturnEmptyCollectionWhenNoMatchingItemsFound() {
        when(storageService.getAllSearchable()).thenReturn(List.of(milk, breadArticle));
        Collection<SearchResult> results = searchService.search("Water");
        assertThat(results).isEmpty();
    }

    /**
     * Поиск, когда есть подходящий объект
     */
    @Test
    void shouldReturnOneResultWhenMatchingItemExists() {
        Product testProduct = new SimpleProduct(UUID.randomUUID(), "TestProduct", 100);
        when(storageService.getAllSearchable()).thenReturn(List.of(testProduct));

        Collection<SearchResult> results = searchService.search("Test");

        assertThat(results).hasSize(1);
        assertEquals("TestProduct", results.iterator().next().getName());
    }


    /**
     * Поиск с разным регистром символов
     */
    @Test
    void shouldFindItemCaseInsensitively() {
        when(storageService.getAllSearchable()).thenReturn(List.of(milk));

        // Ищем "milk" маленькими буквами (в базе записано "Milk")
        Collection<SearchResult> results = searchService.search("milk");

        assertEquals(1, results.size(), "Поиск должен работать независимо от регистра букв");
        assertEquals("Milk", results.iterator().next().getName());
    }

    /**
     * Несколько совпадений в поиске
     */
    @Test
    void shouldReturnMultipleResultsWhenMultipleItemsMatchQuery() {
        Product meat = new SimpleProduct(UUID.randomUUID(), "Fresh Meat", 500);
        Product meatPie = new SimpleProduct(UUID.randomUUID(), "Meat Pie", 150);

        when(storageService.getAllSearchable()).thenReturn(List.of(milk, meat, meatPie));

        // Ищем по общему корню "Meat"
        Collection<SearchResult> results = searchService.search("Meat");

        // Должно найтись два объекта (Fresh Meat и Meat Pie), а Milk отфильтроваться
        assertEquals(2, results.size(), "Должны вернуться все подходящие объекты");
    }
}

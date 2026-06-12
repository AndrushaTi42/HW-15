package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.stream.Collectors;

@Service
public class SearchService {
    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    /**
     * Метод поиска по всей базе магазина
     */
    public Collection<SearchResult> search(String query) {
        return storageService.getAllSearchable().stream() // Получаем общий стрим Searchable
                // Фильтруем
                .filter(s -> s.getSearchTerm().toLowerCase().contains(query.toLowerCase()))
                .map(SearchResult::fromSearchable)
                // Собираем в коллекцию (список)
                .collect(Collectors.toList());
    }
}

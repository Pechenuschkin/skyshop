package org.skypro.skyshop.model.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.TreeSet;
import java.util.stream.Collectors;


@Service
public class SearchService {

    private final StorageService storageService;

    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }

    // Метод принимающий строку для поиска и возвращающий коллекцию объектов SearchResult.
    public List<SearchResult> search(String pattern) {
        return this.storageService.getAllSearchable().stream()
                .filter(s -> s.searchTerm().contains(pattern))
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}

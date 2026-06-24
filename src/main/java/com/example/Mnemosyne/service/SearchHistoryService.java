package com.example.Mnemosyne.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.Mnemosyne.model.entity.SearchHistory;
import com.example.Mnemosyne.repository.SearchHistoryRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class SearchHistoryService {

    private SearchHistoryRepository searchHistoryRepository;

    public SearchHistoryService(SearchHistoryRepository searchHistoryRepository) {
        this.searchHistoryRepository = searchHistoryRepository;
    }
    

    public SearchHistory saveSearch(SearchHistory searchHistory) {
        return searchHistoryRepository.save(searchHistory);
    }


    public Optional<SearchHistory> getSearchResultById(Long id) {
        return searchHistoryRepository.findById(id);
    }
}

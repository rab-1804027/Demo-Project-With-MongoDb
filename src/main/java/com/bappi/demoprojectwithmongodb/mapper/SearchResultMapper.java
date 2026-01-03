package com.bappi.demoprojectwithmongodb.mapper;

import com.bappi.demoprojectwithmongodb.dto.PaginationInfoDto;
import com.bappi.demoprojectwithmongodb.dto.SearchResultDataDto;
import com.bappi.demoprojectwithmongodb.dto.SearchResultDto;
import com.bappi.demoprojectwithmongodb.entity.SearchResult;

import java.util.List;

public class SearchResultMapper {

    public static SearchResultDto toSearchResultDto(String columnName, List<SearchResult> searchResultList, List<PaginationInfoDto> paginationInfoDto){
        long total = 0;
        if(!paginationInfoDto.isEmpty())
            total = paginationInfoDto.getFirst().getTotalNumberOfElements();
        return SearchResultDto.builder()
                .columnName(columnName)
                .searchResultDataDtoList(toSearchResultDataDto(searchResultList))
                .total(total)
                .build();
    }

    public static List<SearchResultDataDto> toSearchResultDataDto(List<SearchResult> searchResultList){
        return searchResultList.stream()
                .map(searchResult -> SearchResultDataDto.builder()
                        .result(searchResult.getResult())
                        .count(searchResult.getCount())
                        .build())
                .toList();
    }
}

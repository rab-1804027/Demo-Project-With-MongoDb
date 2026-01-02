package com.bappi.demoprojectwithmongodb.dto;

import com.bappi.demoprojectwithmongodb.entity.SearchResult;

import java.util.List;

public class SearchResultInfoDto {
    public List<SearchResult> results;
    public List<PaginatonaInfoDto> paginationInfo;
}

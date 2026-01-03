package com.bappi.demoprojectwithmongodb.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

import java.util.List;

@Builder
public record SearchResultDto(@JsonProperty("columnName") String columnName,
                              @JsonProperty("results") List<SearchResultDataDto> searchResultDataDtoList,
                              long total){

}

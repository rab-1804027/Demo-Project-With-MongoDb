package com.bappi.demoprojectwithmongodb.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;

@Builder
public record SearchResultDataDto(@JsonProperty("result") String result,
                                  long count) {
}

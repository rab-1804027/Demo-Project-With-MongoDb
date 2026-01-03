package com.bappi.demoprojectwithmongodb.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Builder
@AllArgsConstructor
public class SearchResult {

    @Field("_id")
    private String result;

    private long count;
}

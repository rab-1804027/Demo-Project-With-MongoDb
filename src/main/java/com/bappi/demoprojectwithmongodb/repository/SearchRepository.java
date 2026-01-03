package com.bappi.demoprojectwithmongodb.repository;

import com.bappi.demoprojectwithmongodb.dto.PaginationInfoDto;
import com.bappi.demoprojectwithmongodb.dto.SearchResultInfoDto;
import com.bappi.demoprojectwithmongodb.entity.SearchResult;
import lombok.extern.slf4j.Slf4j;
import org.bson.Document;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Slf4j
public class SearchRepository {

    private final MongoTemplate mongoTemplate;

    public SearchRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public void save(Document document) {
        mongoTemplate.getCollection("data").insertOne(document);
    }

    public List<SearchResultInfoDto> getOmniSearchResult(Aggregation aggregation){
        return  mongoTemplate
                .aggregate(aggregation, "data", SearchResultInfoDto.class)
                .getMappedResults();
    }
}

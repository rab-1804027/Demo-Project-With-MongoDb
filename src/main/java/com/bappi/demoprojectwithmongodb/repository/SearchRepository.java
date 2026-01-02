package com.bappi.demoprojectwithmongodb.repository;

import com.bappi.demoprojectwithmongodb.dto.PaginatonaInfoDto;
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
        return mongoTemplate
                .aggregate(aggregation, "data", SearchResultInfoDto.class)
                .getMappedResults();

    }

    public List<SearchResult> getSearchResultByCidAndProcId(Aggregation aggregation){
        return mongoTemplate
                .aggregate(aggregation, "data", SearchResult.class)
                .getMappedResults();
    }

    public int getTotalNumberOfElements(Aggregation aggregation){
        int total = 0;
        try {
             PaginatonaInfoDto paginatonaInfoDto=  mongoTemplate
                    .aggregate(aggregation, "data", PaginatonaInfoDto.class)
                    .getMappedResults()
                    .getFirst();
             total = paginatonaInfoDto.totalNumberOfElements();
        }catch (Exception e){
            log.error("Error message: {}",e.getMessage());
        }
        return total;
    }
}

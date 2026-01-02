package com.bappi.demoprojectwithmongodb.service;

import com.bappi.demoprojectwithmongodb.dto.SearchResultDto;
import com.bappi.demoprojectwithmongodb.dto.SearchResultInfoDto;
import com.bappi.demoprojectwithmongodb.mapper.SearchResultMapper;
import com.bappi.demoprojectwithmongodb.repository.SearchRepository;
import com.bappi.demoprojectwithmongodb.util.RandomGenerator;
import org.bson.Document;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class SearchService {

    private final SearchRepository searchRepository;
    private final MongoTemplate mongoTemplate;

    public SearchService(SearchRepository searchRepository, MongoTemplate mongoTemplate) {
        this.searchRepository = searchRepository;
        this.mongoTemplate = mongoTemplate;
    }


    public void save(){

        for(int i=0;i<2;i++){
            String cid = RandomGenerator.randomCid();
            String proc_id = RandomGenerator.randomProcId(5);

            Document document = new Document();
            document.append("cid", "abcd");
            document.append("proc_id", "1232");
            document.append("fileidtype", "dfd");
            document.append("name", "");
            document.append("addr1","    addr1".trim());
            document.append("addr2","   addr2    ".trim());
            document.append("addr3","addr3");
            document.append("addr4","      ");
            document.append("addr5","");
            document.append("addr6","     addr6    D     EFFGHIJ".trim());

//        List<String> address = new ArrayList<>();
//        String addre = "addr";
//        for(Integer number = 1; number <= 7; number++){
//            address.add(document.getString("addr"+ number.toString()));
//        }
//        String fullAddress = address.stream()
//                                .filter(addr -> !addr.trim().isEmpty())
//                                .collect(Collectors.joining(" "));
//        System.out.println(fulladdress);

            String fullAddress = ""; boolean foundNonEmptyAddress = false;
            for(int number= 1; number <= 6; number++){
                String addr = document.getString("addr"+number);
                if(!addr.trim().isEmpty()){
                    fullAddress+= (foundNonEmptyAddress) ? " "+addr : addr;
                    foundNonEmptyAddress = true;
                }
            }
            document.append("fullAddress",fullAddress);

            searchRepository.save(document);
        }
    }

    public SearchResultDto getOmniSearchResult(String cid, String proc_id, String searchKey){

        String searchKeyPattern = getSearchKeyPattern(searchKey);

        List<SearchResultInfoDto> searchResultInfoDtos = getSearchResultByCidAndProcId(cid, proc_id, searchKeyPattern);
        System.out.println(searchResultInfoDtos.getFirst().results);
        System.out.println(searchResultInfoDtos.getFirst().paginationInfo);

        return SearchResultMapper.toSearchResultDto("FullAddress", searchResultInfoDtos.getFirst().results, searchResultInfoDtos.getFirst().paginationInfo);
    }

//    public SearchResultDto getJobSearchResult(String cid, String proc_id, String searchKey){
//
//        String searchKeyPattern = getSearchKeyPattern(searchKey);
//
//        List<SearchResult> searchResultList = getSearchResultByCidAndProcId(cid, proc_id, searchKeyPattern);
//        int totalNumberOfElements = getTotalNoOfElementsForPaginationInformation(cid, proc_id, searchKeyPattern);
//
//        return SearchResultMapper.toSearchResultDto("fullAddress", searchResultList, totalNumberOfElements);
//    }

    public List<SearchResultInfoDto> getSearchResultByCidAndProcId(String cid, String proc_id, String searchKey){

        MatchOperation matchOperation = Aggregation.match(
                Criteria.where("cid").is(cid)
                        .and("proc_id").is(proc_id)
                        .and("fileidtype").ne("prf")
                        .and("fullAddress").regex(searchKey,"i")
        );

        ProjectionOperation projectionOperation = Aggregation.project("_id", "fileidtype", "fullAddress");

        GroupOperation groupOperation = Aggregation.group("fullAddress").count().as("count");

        LimitOperation limitOperation = Aggregation.limit(5);
        SkipOperation skipOperation = Aggregation.skip(0);
        SortOperation sortOperation = Aggregation.sort(Sort.by(Sort.Direction.ASC, "_id"));

        FacetOperation facetOperation = Aggregation.facet(
                projectionOperation,
                groupOperation,
                limitOperation,
                skipOperation,
                sortOperation)
                .as("results")
                .and(Aggregation.count().as("totalNumberOfElements"))
                .as("paginationInfo");

        Aggregation aggregation = Aggregation.newAggregation(matchOperation,
                facetOperation);

        return searchRepository.getOmniSearchResult(aggregation);
    }

    public int getTotalNoOfElementsForPaginationInformation(String cid, String proc_id, String searchKey){

        MatchOperation cidProcMatch = Aggregation.match(
                Criteria.where("cid").is(cid)
                        .and("proc_id").is(proc_id)
                        .and("fileidtype").ne("prf")
                        .and("fullAddress").regex(searchKey,"i")
        );

        ProjectionOperation projectionOperation = Aggregation.project("_id", "fileidtype", "fullAddress");

        CountOperation countOperation = Aggregation.count().as("totalNumberOfElements");

        Aggregation aggregation = Aggregation.newAggregation(cidProcMatch,
                projectionOperation,
                countOperation);

        return searchRepository.getTotalNumberOfElements(aggregation);
    }

    public String getSearchKeyPattern(String searchKey){
        return Arrays.stream(searchKey.split("\\s"))
                .map(Pattern::quote)
                .collect(Collectors.joining(".*",".*",".*"));
    }

}

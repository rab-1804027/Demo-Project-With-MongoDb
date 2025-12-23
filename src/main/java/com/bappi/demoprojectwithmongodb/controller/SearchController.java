package com.bappi.demoprojectwithmongodb.controller;

import com.bappi.demoprojectwithmongodb.dto.SearchResultDto;
import com.bappi.demoprojectwithmongodb.entity.SearchResult;
import com.bappi.demoprojectwithmongodb.service.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping("/save")
    public void save() {
        searchService.save();
        System.out.println("save done");
    }

    @GetMapping("/{cid}/{proc_id}")
    public ResponseEntity<?> getSearchResult(@PathVariable("cid") String cid,
                                             @PathVariable("proc_id") String proc_id,
                                             @RequestParam("searchKey") String searchKey){

        Instant start = Instant.now();
        System.out.println("Method Started at " + start);

//        List<SearchResult> results = searchService.getSearchResultByCidAndProcId(cid, proc_id, searchKey);
//
//        int totalNumberOfElements = searchService.getTotalNoOfElementsForPaginationInformation(cid, proc_id, searchKey);
//        System.out.println(totalNumberOfElements);

        SearchResultDto searchResultDto = searchService.getJobSearchResult(cid, proc_id, searchKey);

        Instant end = Instant.now();
        System.out.println("Method Ended at " + end);

        return ResponseEntity.ok(searchResultDto);
    }
}

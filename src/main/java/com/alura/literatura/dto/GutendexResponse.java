package com.alura.literatura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexResponse {
    private Integer count;
    private String next;
    private String previous;
    private List<GutendexBookDto> results;

    public Integer getCount() { return count; }
    public String getNext() { return next; }
    public String getPrevious() { return previous; }
    public List<GutendexBookDto> getResults() { return results; }
    public void setCount(Integer count) { this.count = count; }
    public void setNext(String next) { this.next = next; }
    public void setPrevious(String previous) { this.previous = previous; }
    public void setResults(List<GutendexBookDto> results) { this.results = results; }
}


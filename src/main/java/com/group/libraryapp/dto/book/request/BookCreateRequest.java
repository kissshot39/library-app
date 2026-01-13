package com.group.libraryapp.dto.book.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class BookCreateRequest {

    private String name;

//    protected BookCreateRequest() {}

//    public BookCreateRequest( String name) {
//        this.name = name;
//    }

    public String getName() {
        return name;
    }
}

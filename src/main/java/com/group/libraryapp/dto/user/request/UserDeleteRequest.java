package com.group.libraryapp.dto.user.request;

public class UserDeleteRequest {
    final private String name;

    public UserDeleteRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

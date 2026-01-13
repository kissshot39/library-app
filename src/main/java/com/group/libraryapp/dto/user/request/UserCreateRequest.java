package com.group.libraryapp.dto.user.request;

public class UserCreateRequest {

    final private String name;
    final private int age;

    public UserCreateRequest(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

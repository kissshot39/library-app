package com.group.libraryapp.dto.user.request;

public class UserUpdateRequest {
    final private Long id;
    final private String name;
    final private int age;

    public UserUpdateRequest(Long id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}

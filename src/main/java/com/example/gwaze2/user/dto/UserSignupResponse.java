package com.example.gwaze2.user.dto;

import lombok.Getter;

@Getter
public class UserSignupResponse {

    private final Long id;
    private final String email;

    public UserSignupResponse(Long id, String email) {
        this.id = id;
        this.email = email;
    }
}

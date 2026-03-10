package com.board.api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardCreateRequest {

    private Long categoryId;
    private String title;
    private String content;
    private String createUser;
    private String password;
    private String passwordConfirm;
}

package com.board.api.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BoardUpdateRequest {

    private String title;
    private String content;
    private String createUser;
    private String password;
    private List<Long> deleteAttachmentIds;
}

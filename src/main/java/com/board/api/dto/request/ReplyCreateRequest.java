package com.board.api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReplyCreateRequest {

    private Long boardId;
    private Long parentReplyId;
    private String createUser;
    private String content;
}

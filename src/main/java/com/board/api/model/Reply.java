package com.board.api.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Reply {

    private Long replyId;
    private Long boardId;
    private Long parentReplyId;
    private String createUser;
    private String content;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private Boolean isUsable;
    private Integer depth;
    private List<Reply> children = new ArrayList<>();
}

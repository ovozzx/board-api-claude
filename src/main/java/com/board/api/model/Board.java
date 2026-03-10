package com.board.api.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Board {

    private Long boardId;
    private Long categoryId;
    private String categoryName;
    private String title;
    private String content;
    private String createUser;
    private String userPassword;
    private Integer viewCount;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private Boolean isUsable;
    private Boolean hasAttachment;
    private List<Attachment> attachments;
    private List<Reply> replies;
}

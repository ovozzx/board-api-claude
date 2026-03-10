package com.board.api.dto.response;

import com.board.api.model.Attachment;
import com.board.api.model.Reply;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class BoardDetailResponse {

    private Long boardId;
    private Long categoryId;
    private String categoryName;
    private String title;
    private String content;
    private String createUser;
    private Integer viewCount;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private List<Attachment> attachments;
    private List<Reply> replies;
}

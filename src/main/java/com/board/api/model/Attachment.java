package com.board.api.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class Attachment {

    private Long attachmentId;
    private Long boardId;
    private String originalName;
    private String saveName;
    private String filePath;
    private String fileExt;
    private Long fileSize;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;
    private Boolean isUsable;
}

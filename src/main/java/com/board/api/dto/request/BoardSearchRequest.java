package com.board.api.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BoardSearchRequest {

    private String startDate;
    private String endDate;
    private Long categoryId;
    private String keyword;
    private String keywordType;
    private Integer page = 1;
    private Integer size = 10;

    public int getOffset() {
        return (page - 1) * size;
    }
}

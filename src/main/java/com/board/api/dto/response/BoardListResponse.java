package com.board.api.dto.response;

import com.board.api.model.Board;
import com.board.api.model.Category;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class BoardListResponse {

    private List<Board> boards;
    private int totalCount;
    private int page;
    private int size;
    private int totalPages;
    private List<Category> categories;
}

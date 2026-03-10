package com.board.api.mapper;

import com.board.api.dto.request.BoardSearchRequest;
import com.board.api.model.Board;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BoardMapper {

    List<Board> selectBoardList(BoardSearchRequest request);

    int selectBoardCount(BoardSearchRequest request);

    Board selectBoardById(@Param("boardId") Long boardId);

    void insertBoard(Board board);

    void updateBoard(Board board);

    void softDeleteBoard(@Param("boardId") Long boardId);

    void incrementViewCount(@Param("boardId") Long boardId);

    String selectPasswordByBoardId(@Param("boardId") Long boardId);
}

package com.board.api.mapper;

import com.board.api.model.Reply;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ReplyMapper {

    List<Reply> selectRepliesByBoardId(@Param("boardId") Long boardId);

    Reply selectReplyById(@Param("replyId") Long replyId);

    void insertReply(Reply reply);

    void softDeleteRepliesByBoardId(@Param("boardId") Long boardId);
}

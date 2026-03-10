package com.board.api.mapper;

import com.board.api.model.Attachment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface AttachmentMapper {

    List<Attachment> selectAttachmentsByBoardId(@Param("boardId") Long boardId);

    Attachment selectAttachmentById(@Param("attachmentId") Long attachmentId);

    void insertAttachment(Attachment attachment);

    void softDeleteAttachment(@Param("attachmentId") Long attachmentId);

    void softDeleteAttachmentsByBoardId(@Param("boardId") Long boardId);
}

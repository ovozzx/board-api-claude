package com.board.api.service;

import com.board.api.dto.request.ReplyCreateRequest;
import com.board.api.mapper.ReplyMapper;
import com.board.api.model.Reply;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReplyService {

    private static final int MAX_DEPTH = 4;

    private final ReplyMapper replyMapper;

    public List<Reply> getReplies(Long boardId) {
        List<Reply> flatReplies = replyMapper.selectRepliesByBoardId(boardId);
        return buildReplyTree(flatReplies);
    }

    public Reply createReply(ReplyCreateRequest request) {
        Reply reply = new Reply();
        reply.setBoardId(request.getBoardId());
        reply.setParentReplyId(request.getParentReplyId());
        reply.setCreateUser(request.getCreateUser());
        reply.setContent(request.getContent());

        if (request.getParentReplyId() != null) {
            Reply parentReply = replyMapper.selectReplyById(request.getParentReplyId());
            if (parentReply == null) {
                throw new IllegalArgumentException("부모 댓글을 찾을 수 없습니다.");
            }
            int parentDepth = parentReply.getDepth() != null ? parentReply.getDepth() : 0;
            if (parentDepth >= MAX_DEPTH) {
                throw new IllegalArgumentException("최대 답글 깊이(" + MAX_DEPTH + ")를 초과했습니다.");
            }
            reply.setDepth(parentDepth + 1);
        } else {
            reply.setDepth(0);
        }

        replyMapper.insertReply(reply);
        return replyMapper.selectReplyById(reply.getReplyId());
    }

    public void deleteRepliesByBoardId(Long boardId) {
        replyMapper.softDeleteRepliesByBoardId(boardId);
    }

    private List<Reply> buildReplyTree(List<Reply> flatReplies) {
        Map<Long, Reply> replyMap = new LinkedHashMap<>();
        List<Reply> rootReplies = new ArrayList<>();

        for (Reply reply : flatReplies) {
            reply.setChildren(new ArrayList<>());
            replyMap.put(reply.getReplyId(), reply);
        }

        for (Reply reply : flatReplies) {
            if (reply.getParentReplyId() == null) {
                rootReplies.add(reply);
            } else {
                Reply parent = replyMap.get(reply.getParentReplyId());
                if (parent != null) {
                    parent.getChildren().add(reply);
                } else {
                    rootReplies.add(reply);
                }
            }
        }

        return rootReplies;
    }
}

package com.board.api.controller;

import com.board.api.dto.request.ReplyCreateRequest;
import com.board.api.dto.response.ApiResponse;
import com.board.api.model.Reply;
import com.board.api.service.ReplyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ReplyController {

    private final ReplyService replyService;

    @GetMapping("/boards/{boardId}/replies")
    public ResponseEntity<ApiResponse<List<Reply>>> getReplies(@PathVariable("boardId") Long boardId) {
        List<Reply> replies = replyService.getReplies(boardId);
        return ResponseEntity.ok(ApiResponse.success(replies));
    }

    @PostMapping("/replies")
    public ResponseEntity<ApiResponse<Reply>> createReply(@RequestBody ReplyCreateRequest request) {
        Reply reply = replyService.createReply(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(reply, "댓글이 등록되었습니다."));
    }
}

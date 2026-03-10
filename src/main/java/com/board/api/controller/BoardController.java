package com.board.api.controller;

import com.board.api.dto.request.BoardCreateRequest;
import com.board.api.dto.request.BoardDeleteRequest;
import com.board.api.dto.request.BoardSearchRequest;
import com.board.api.dto.request.BoardUpdateRequest;
import com.board.api.dto.response.ApiResponse;
import com.board.api.dto.response.BoardDetailResponse;
import com.board.api.dto.response.BoardListResponse;
import com.board.api.model.Board;
import com.board.api.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping("/boards")
    public ResponseEntity<ApiResponse<BoardListResponse>> getBoards(BoardSearchRequest request) {
        BoardListResponse response = boardService.getBoards(request);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/boards/{id}")
    public ResponseEntity<ApiResponse<BoardDetailResponse>> getBoardDetail(@PathVariable("id") Long id) {
        BoardDetailResponse response = boardService.getBoardDetail(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/boards")
    public ResponseEntity<ApiResponse<Board>> createBoard(
            @RequestParam("categoryId") Long categoryId,
            @RequestParam("title") String title,
            @RequestParam("content") String content,
            @RequestParam("createUser") String createUser,
            @RequestParam("password") String password,
            @RequestParam("passwordConfirm") String passwordConfirm,
            @RequestParam(value = "files", required = false) List<MultipartFile> files) {

        BoardCreateRequest request = new BoardCreateRequest();
        request.setCategoryId(categoryId);
        request.setTitle(title);
        request.setContent(content);
        request.setCreateUser(createUser);
        request.setPassword(password);
        request.setPasswordConfirm(passwordConfirm);

        Board board = boardService.createBoard(request, files);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(board, "게시글이 등록되었습니다."));
    }

    @PutMapping("/boards/{id}")
    public ResponseEntity<ApiResponse<Board>> updateBoard(
            @PathVariable("id") Long id,
            @RequestParam("title") String title,
            @RequestParam("content") String content,
            @RequestParam("createUser") String createUser,
            @RequestParam("password") String password,
            @RequestParam(value = "deleteAttachmentIds", required = false) List<Long> deleteAttachmentIds,
            @RequestParam(value = "files", required = false) List<MultipartFile> files) {

        BoardUpdateRequest request = new BoardUpdateRequest();
        request.setTitle(title);
        request.setContent(content);
        request.setCreateUser(createUser);
        request.setPassword(password);
        request.setDeleteAttachmentIds(deleteAttachmentIds);

        Board board = boardService.updateBoard(id, request, files);
        return ResponseEntity.ok(ApiResponse.success(board, "게시글이 수정되었습니다."));
    }

    @PostMapping("/boards/{id}/delete")
    public ResponseEntity<ApiResponse<Void>> deleteBoard(
            @PathVariable("id") Long id,
            @RequestBody BoardDeleteRequest request) {
        boardService.deleteBoard(id, request);
        return ResponseEntity.ok(ApiResponse.success(null, "게시글이 삭제되었습니다."));
    }
}

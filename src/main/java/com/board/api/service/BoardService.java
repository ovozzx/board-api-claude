package com.board.api.service;

import com.board.api.dto.request.BoardCreateRequest;
import com.board.api.dto.request.BoardDeleteRequest;
import com.board.api.dto.request.BoardSearchRequest;
import com.board.api.dto.request.BoardUpdateRequest;
import com.board.api.dto.response.BoardDetailResponse;
import com.board.api.dto.response.BoardListResponse;
import com.board.api.exception.BoardNotFoundException;
import com.board.api.exception.PasswordMismatchException;
import com.board.api.mapper.BoardMapper;
import com.board.api.model.Attachment;
import com.board.api.model.Board;
import com.board.api.model.Category;
import com.board.api.model.Reply;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {

    private final BoardMapper boardMapper;
    private final CategoryService categoryService;
    private final AttachmentService attachmentService;
    private final ReplyService replyService;

    public BoardListResponse getBoards(BoardSearchRequest request) {
        List<Board> boards = boardMapper.selectBoardList(request);
        int totalCount = boardMapper.selectBoardCount(request);
        int totalPages = (int) Math.ceil((double) totalCount / request.getSize());
        List<Category> categories = categoryService.getAllCategories();

        return BoardListResponse.builder()
                .boards(boards)
                .totalCount(totalCount)
                .page(request.getPage())
                .size(request.getSize())
                .totalPages(totalPages)
                .categories(categories)
                .build();
    }

    @Transactional
    public BoardDetailResponse getBoardDetail(Long boardId) {
        boardMapper.incrementViewCount(boardId);

        Board board = boardMapper.selectBoardById(boardId);
        if (board == null) {
            throw new BoardNotFoundException(boardId);
        }

        List<Attachment> attachments = attachmentService.getAttachmentsByBoardId(boardId);
        List<Reply> replies = replyService.getReplies(boardId);

        return BoardDetailResponse.builder()
                .boardId(board.getBoardId())
                .categoryId(board.getCategoryId())
                .categoryName(board.getCategoryName())
                .title(board.getTitle())
                .content(board.getContent())
                .createUser(board.getCreateUser())
                .viewCount(board.getViewCount())
                .createDate(board.getCreateDate())
                .modifyDate(board.getModifyDate())
                .attachments(attachments)
                .replies(replies)
                .build();
    }

    @Transactional
    public Board createBoard(BoardCreateRequest request, List<MultipartFile> files) {
        if (!request.getPassword().equals(request.getPasswordConfirm())) {
            throw new PasswordMismatchException("비밀번호와 비밀번호 확인이 일치하지 않습니다.");
        }

        Board board = new Board();
        board.setCategoryId(request.getCategoryId());
        board.setTitle(request.getTitle());
        board.setContent(request.getContent());
        board.setCreateUser(request.getCreateUser());
        board.setUserPassword(request.getPassword());

        boardMapper.insertBoard(board);

        attachmentService.saveFiles(board.getBoardId(), files);

        return boardMapper.selectBoardById(board.getBoardId());
    }

    @Transactional
    public Board updateBoard(Long boardId, BoardUpdateRequest request, List<MultipartFile> files) {
        verifyPassword(boardId, request.getPassword());

        Board board = boardMapper.selectBoardById(boardId);
        if (board == null) {
            throw new BoardNotFoundException(boardId);
        }

        board.setTitle(request.getTitle());
        board.setContent(request.getContent());
        board.setCreateUser(request.getCreateUser());
        boardMapper.updateBoard(board);

        if (request.getDeleteAttachmentIds() != null) {
            for (Long attachmentId : request.getDeleteAttachmentIds()) {
                attachmentService.deleteAttachment(attachmentId);
            }
        }

        attachmentService.saveFiles(boardId, files);

        return boardMapper.selectBoardById(boardId);
    }

    @Transactional
    public void deleteBoard(Long boardId, BoardDeleteRequest request) {
        verifyPassword(boardId, request.getPassword());

        Board board = boardMapper.selectBoardById(boardId);
        if (board == null) {
            throw new BoardNotFoundException(boardId);
        }

        attachmentService.deleteAttachmentsByBoardId(boardId);
        replyService.deleteRepliesByBoardId(boardId);
        boardMapper.softDeleteBoard(boardId);
    }

    private void verifyPassword(Long boardId, String password) {
        String storedPassword = boardMapper.selectPasswordByBoardId(boardId);
        if (storedPassword == null) {
            throw new BoardNotFoundException(boardId);
        }
        if (!storedPassword.equals(password)) {
            throw new PasswordMismatchException();
        }
    }
}

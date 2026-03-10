package com.board.api.service;

import com.board.api.mapper.AttachmentMapper;
import com.board.api.model.Attachment;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AttachmentService {

    private final AttachmentMapper attachmentMapper;

    @Value("${file.upload-dir}")
    private String uploadDir;

    public List<Attachment> getAttachmentsByBoardId(Long boardId) {
        return attachmentMapper.selectAttachmentsByBoardId(boardId);
    }

    public Attachment getAttachmentById(Long attachmentId) {
        Attachment attachment = attachmentMapper.selectAttachmentById(attachmentId);
        if (attachment == null) {
            throw new IllegalArgumentException("첨부파일을 찾을 수 없습니다. ID: " + attachmentId);
        }
        return attachment;
    }

    public void saveFiles(Long boardId, List<MultipartFile> files) {
        if (files == null || files.isEmpty()) {
            return;
        }

        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            try {
                Files.createDirectories(uploadPath);
            } catch (IOException e) {
                throw new RuntimeException("업로드 디렉토리 생성에 실패했습니다.", e);
            }
        }

        for (MultipartFile file : files) {
            if (file.isEmpty()) {
                continue;
            }

            String originalName = file.getOriginalFilename();
            String fileExt = extractExtension(originalName);
            String saveName = UUID.randomUUID().toString() + "." + fileExt;
            String filePath = uploadDir + File.separator + saveName;

            try {
                file.transferTo(new File(filePath));
            } catch (IOException e) {
                log.error("파일 저장 실패: {}", originalName, e);
                throw new RuntimeException("파일 저장에 실패했습니다: " + originalName, e);
            }

            Attachment attachment = new Attachment();
            attachment.setBoardId(boardId);
            attachment.setOriginalName(originalName);
            attachment.setSaveName(saveName);
            attachment.setFilePath(filePath);
            attachment.setFileExt(fileExt);
            attachment.setFileSize(file.getSize());

            attachmentMapper.insertAttachment(attachment);
        }
    }

    public void deleteAttachment(Long attachmentId) {
        attachmentMapper.softDeleteAttachment(attachmentId);
    }

    public void deleteAttachmentsByBoardId(Long boardId) {
        attachmentMapper.softDeleteAttachmentsByBoardId(boardId);
    }

    private String extractExtension(String filename) {
        if (filename == null || !filename.contains(".")) {
            return "";
        }
        return filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
    }
}

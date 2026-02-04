package com.drive.controller;

import com.drive.dto.FileResponse;
import com.drive.entity.FileMetadata;
import com.drive.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<FileResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("userEmail") String userEmail
    ) {
        FileMetadata metadata = fileService.uploadFile(file, userEmail);
        return ResponseEntity.ok(mapToResponse(metadata));
    }

    @GetMapping
    public ResponseEntity<List<FileResponse>> getUserFiles(
            @RequestParam String userEmail
    ) {
        List<FileMetadata> files = fileService.getFilesForUser(userEmail);
        return ResponseEntity.ok(
                files.stream()
                        .map(this::mapToResponse)
                        .collect(Collectors.toList())
        );
    }

    private FileResponse mapToResponse(FileMetadata metadata) {
        return FileResponse.builder()
                .id(metadata.getId())
                .fileName(metadata.getFileName())
                .fileType(metadata.getFileType())
                .fileSize(metadata.getFileSize())
                .uploadedAt(metadata.getUploadedAt())
                .build();
    }
}

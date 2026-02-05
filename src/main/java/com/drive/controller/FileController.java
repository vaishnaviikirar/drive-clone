package com.drive.controller;

import com.drive.dto.FileResponse;
import com.drive.entity.FileMetadata;
import com.drive.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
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
            Authentication authentication
    ) {
        String email = authentication.getName();
        FileMetadata metadata = fileService.uploadFile(file, email);
        return ResponseEntity.ok(mapToResponse(metadata));
    }

    @GetMapping
    public ResponseEntity<List<FileResponse>> getUserFiles(
            Authentication authentication
    ) {
        String email = authentication.getName();
        List<FileMetadata> files = fileService.getFilesForUser(email);

        return ResponseEntity.ok(
                files.stream()
                        .map(this::mapToResponse)
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable Long id,
            Authentication authentication
    ) throws IOException {
        String email = authentication.getName();
        FileMetadata file = fileService.getFile(id, email);

        FileSystemResource resource = new FileSystemResource(file.getStoragePath());

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + file.getFileName() + "\"")
                .contentLength(resource.contentLength())
                .body(resource);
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

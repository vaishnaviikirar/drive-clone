package com.drive.service;

import com.drive.entity.FileMetadata;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {

    FileMetadata uploadFile(MultipartFile file, String userEmail);

    List<FileMetadata> getFilesForUser(String userEmail);

    FileMetadata getFile(Long id, String email);
}

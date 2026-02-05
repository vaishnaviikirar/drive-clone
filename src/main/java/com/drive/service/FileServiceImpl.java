package com.drive.service;

import com.drive.entity.FileMetadata;
import com.drive.entity.User;
import com.drive.repository.FileMetadataRepository;
import com.drive.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FileMetadataRepository fileMetadataRepository;
    private final UserRepository userRepository;

    private static final String BASE_UPLOAD_DIR = "uploads";

    @Override
    public FileMetadata uploadFile(MultipartFile file, String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        try {
            File userDir = new File(BASE_UPLOAD_DIR + "/" + user.getId());
            if (!userDir.exists()) {
                userDir.mkdirs();
            }

            String filePath = userDir.getAbsolutePath() + "/" + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            FileMetadata metadata = FileMetadata.builder()
                    .fileName(file.getOriginalFilename())
                    .fileType(file.getContentType())
                    .fileSize(file.getSize())
                    .storagePath(filePath)
                    .uploadedAt(LocalDateTime.now())
                    .owner(user)
                    .build();

            return fileMetadataRepository.save(metadata);

        } catch (IOException e) {
            throw new RuntimeException("File upload failed");
        }
    }

    @Override
    public List<FileMetadata> getFilesForUser(String userEmail) {
        return List.of();
    }

//    @Override
//    public List<FileMetadata> getFilesForUser(String userEmail) {
//
//        User user = userRepository.findByEmail(userEmail)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        return fileMetadataRepository.findByOwner(user);
//    }

    @Override
    public FileMetadata getFile(Long fileId, String userEmail) {

        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        FileMetadata file = fileMetadataRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("File not found"));

        if (!file.getOwner().getId().equals(user.getId())) {
            throw new RuntimeException("Access denied");
        }

        return file;
    }

}

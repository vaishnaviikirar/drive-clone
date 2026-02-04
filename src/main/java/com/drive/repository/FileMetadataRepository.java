package com.drive.repository;

import com.drive.entity.FileMetadata;
import com.drive.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FileMetadataRepository extends JpaRepository<FileMetadata, Long> {

    List<FileMetadata> findByOwner(User owner);
}

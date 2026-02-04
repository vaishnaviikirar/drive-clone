package com.drive.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class FileResponse {

    private Long id;
    private String fileName;
    private String fileType;
    private long fileSize;
    private LocalDateTime uploadedAt;
}

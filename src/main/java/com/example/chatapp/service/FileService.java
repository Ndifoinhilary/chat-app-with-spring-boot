package com.example.chatapp.service;

import lombok.NonNull;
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

import static java.io.File.separator;
import static java.lang.System.currentTimeMillis;

@Service
@RequiredArgsConstructor
@Slf4j
public class FileService {

    @Value("${application.file.uploads.media-output.path}")
    private String fileUploadPath;

    public String saveFile(@NonNull MultipartFile file, @NonNull String userId) {
        final String fileUploadSubPath = "users" + separator + userId;
        return uploadFile(file, fileUploadSubPath);
    }

    private String uploadFile(@NonNull MultipartFile file, @NonNull String fileUploadSubPath) {
        final String finalUploadPath = fileUploadPath + separator + fileUploadSubPath;
        File uploadFile = new File(finalUploadPath);
        boolean createFolder = uploadFile.mkdirs();
        if (!createFolder) {
            log.warn("Folder {} could not be created", fileUploadPath);
            return "";
        }

        final String fileExtension = getFileExtension(file.getOriginalFilename());
        String targetFileName = finalUploadPath + separator + currentTimeMillis() + fileExtension;
        Path targetFilePath = Paths.get(targetFileName);
        try {
            Files.write(targetFilePath, file.getBytes());
            return targetFileName;
        } catch (IOException e) {
            log.error("Error while trying to save the file {}", targetFileName, e);
            throw new RuntimeException(e);
        }
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || fileName.isEmpty()) {
            return null;
        }
        int index = fileName.lastIndexOf('.');
        if (index == -1) {
            return "";
        }
        return fileName.substring(index + 1).toLowerCase();
    }
}

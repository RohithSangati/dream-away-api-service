package com.dreamaway.api.service.implementations;

import com.dreamaway.api.entity.File;
import com.dreamaway.api.repository.FileRepository;
import com.dreamaway.api.service.interfaces.IFileUploadService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@Service
public class LocalIFileUploadService implements IFileUploadService {

    private final String uploadDir = "uploads/";
    private final FileRepository fileRepository;

    public LocalIFileUploadService(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @Override
    public File uploadFile(MultipartFile file, String destinationFilePath) throws IOException {
        return this.uploadFile(file, destinationFilePath, true);
    }

    public File uploadFile(MultipartFile file, String destinationFilePath, Boolean replace) throws IOException {
        if (file == null) {
            throw new RuntimeException("File is empty!");
        }
        Path uploadPath = Paths.get(System.getProperty("user.dir"), uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        Path filePath = uploadPath.resolve(destinationFilePath);
        if (!replace && Files.exists(filePath)) {
            throw new RuntimeException(destinationFilePath + " already exists!");
        }
        file.transferTo(filePath.toFile());
        return File.builder()
                .fileType(file.getContentType())
                .fileName(file.getOriginalFilename())
                .fileSize(file.getSize())
                .fileKey(destinationFilePath)
                .build();
    }

    public void deleteFile(File file, Boolean deleteFromDB) throws IOException {
        if (file == null) {
            return;
        }
        Path uploadPath = Paths.get(System.getProperty("user.dir"), uploadDir);
        Path filePathToBeRemoved = uploadPath.resolve(file.getFileKey());
        if (Files.exists(filePathToBeRemoved)) {
            Files.delete(filePathToBeRemoved);
            if (deleteFromDB) {
                fileRepository.deleteById(file.getId());
            }
        }
    }

    @Override
    public void deleteFiles(List<File> filesList, Boolean deleteFromDB) {
        if (filesList == null || filesList.isEmpty()) {
            return;
        }
        for (File file : filesList) {
            try {
                deleteFile(file, deleteFromDB);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public String getFileUrl(String fileKey) {
        if (fileKey == null) {
            return null;
        }
        String baseUrl = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/common-api/files/")
                .build().toUriString();
        return baseUrl + fileKey;
    }
}

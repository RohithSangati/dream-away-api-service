package com.dreamaway.api.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Slf4j
@RestController
@RequestMapping("/common-api")
public class CommonApiController {

    @GetMapping("/files/{fileKey}")
    public ResponseEntity<Resource> getFile(@PathVariable String fileKey) throws MalformedURLException {
        Path uploadPath = Paths.get(System.getProperty("user.dir"), "uploads/");
        Path filePath = uploadPath.resolve(fileKey);
        if (!Files.exists(filePath)) {
            throw new RuntimeException(filePath + " does not exist!");
        }
        Resource resource = new UrlResource(filePath.toUri());
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(resource);
    }

    @GetMapping("/files/download/{filename}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String filename) throws IOException {
        Path path = Paths.get("uploads").resolve(filename).normalize();
        Resource resource = new UrlResource(path.toUri());

        if (!resource.exists()) {
            throw new FileNotFoundException("File not found: " + filename);
        }

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }


}

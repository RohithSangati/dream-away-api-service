package com.dreamaway.api.service.interfaces;

import com.dreamaway.api.entity.File;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface IFileUploadService {

    public File uploadFile(MultipartFile file, String destinationFilePath) throws IOException;

    public File uploadFile(MultipartFile file, String destinationFilePath, Boolean replace) throws IOException;

    public void deleteFile(File file, Boolean deleteFromDB) throws IOException;

    public void deleteFiles(List<File> filesList, Boolean deleteFromDB);

    public String getFileUrl(String fileKey);

}

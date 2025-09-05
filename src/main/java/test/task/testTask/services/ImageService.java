package test.task.testTask.services;

import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class ImageService {

    public static String multiPartToBase64(MultipartFile file) throws IOException {
        byte[] fileContent = file.getBytes();
        String encodedString = java.util.Base64.getEncoder().encodeToString(fileContent);
        return encodedString;
    }

    public static boolean isRequiredType(MultipartFile file) {
        String contentType = file.getContentType();
        return "image/png".equals(contentType) || "image/jpeg".equals(contentType);
    }
}

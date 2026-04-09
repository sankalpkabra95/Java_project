package com.logpulse.service;

import com.logpulse.model.LogEntry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;

@Service
public class LogService {

    @Autowired
    private LogProcessingService processingService;

    public void processFile(InputStream inputStream) {
        try {
            File tempFile = File.createTempFile("upload", ".log");
            Files.copy(inputStream, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            processingService.processLogFile(tempFile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<LogEntry> query(String keyword) {
        return processingService.query(keyword);
    }

    public Map<String, Long> getStats() {
        return processingService.getStats();
    }
}
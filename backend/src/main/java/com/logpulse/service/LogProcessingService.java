package com.logpulse.service;

import com.logpulse.model.LogEntry;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.stream.Collectors;

@Service
public class LogProcessingService {

    private final List<LogEntry> logs = new CopyOnWriteArrayList<>();
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    public void processLogFile(File file) {
        executor.submit(() -> {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;

                while ((line = reader.readLine()) != null) {
                    LogEntry entry = parseLog(line);
                    if (entry != null) {
                        logs.add(entry);
                    }
                }

                System.out.println("Logs processed: " + logs.size());

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    private LogEntry parseLog(String line) {
        try {
            String[] parts = line.split(" ", 3);

            if (parts.length < 3) return null;

            String timestamp = parts[0];
            String level = parts[1];
            String message = parts[2];

            return new LogEntry(timestamp, level, message);

        } catch (Exception e) {
            return null;
        }
    }

    public List<LogEntry> query(String keyword) {
        return logs.stream()
                .filter(log ->
                        log.getMessage().toLowerCase().contains(keyword.toLowerCase()) ||
                        log.getLevel().equalsIgnoreCase(keyword)
                )
                .limit(1000)
                .collect(Collectors.toList());
    }

    public Map<String, Long> getStats() {
        return logs.stream()
                .collect(Collectors.groupingBy(LogEntry::getLevel, Collectors.counting()));
    }
}
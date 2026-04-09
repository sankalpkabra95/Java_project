package com.logpulse.engine;

import com.logpulse.model.LogEntry;

public class LogParser {

    public static LogEntry parse(String line) {
        try {
            String[] parts = line.split(" ", 3);
            return new LogEntry(parts[0], parts[1], parts[2]);
        } catch (Exception e) {
            return new LogEntry("N/A", "INFO", line);
        }
    }
}

package org.example;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.regex.MatchResult;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Task
 */
public class Task {
    private int id;
    private String text;
    public String status;
    private long creationTime;
    private long updateTime;

    public Task(int id, String text, String status, int creationTime, int updateTime) {
        this.id = id;
        this.text = text;
        this.status = status;
        this.creationTime = creationTime;
        this.updateTime = updateTime;
    }

    public Task(int id, String text) {
        this.id = id;
        this.text = text;
        status = "todo";
        creationTime = updateTime = getCurrentEpochTime();
    }

    private long getCurrentEpochTime() {
        Instant now = Instant.now();
        return now.getEpochSecond();
    }

    public String toJson() {
        return String.format(
                """
                        {
                            "id": %d,
                            "text": "%s",
                            "status": "%s",
                            "creation time": %d,
                            "update time": %d
                        }""",
                id,
                text,
                status,
                creationTime,
                updateTime);
    }

    public static Task fromJson(String json) {
        // e-todo: shorten this method
        Scanner scanner = new Scanner(json);

        Stream<MatchResult> fields = scanner.findAll(
                "\\\"(?:id|text|status|creation time|update time)\\\"\\s*:\\s*(\\\"[^\\\"]*\\\"|-?\\d+)");

        String[] fieldArray = fields
                .map(field -> {
                    String value = field.group(1);
                    if (value.startsWith("\"") && value.endsWith("\"")) {
                        return value.substring(1, value.length() - 1);
                    }
                    return value;
                })
                .collect(Collectors.toList())
                .toArray(String[]::new);

        scanner.close();

        return new Task(
                Integer.parseInt(fieldArray[0]),
                fieldArray[1],
                fieldArray[2],
                Integer.parseInt(fieldArray[3]),
                Integer.parseInt(fieldArray[4]));
    }

    public String toPrettyString() {
        return String.format(
                "%d\t%s\t%s\t%s\t%s",
                id,
                text,
                status,
                formatEpochTime(creationTime),
                formatEpochTime(updateTime));
    }

    private String formatEpochTime(long fromEpoch) {
        Instant instant = Instant.ofEpochSecond(fromEpoch);
        ZoneId zoneId = ZoneId.systemDefault();
        LocalDateTime localDateTime = instant.atZone(zoneId).toLocalDateTime();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM yy HH:mm");
        return localDateTime.format(formatter);
    }
}

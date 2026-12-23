package org.example;

/**
 * Task
 */
public class Task {
    private String text;
    String status;
    private int creationTime;
    private int updateTime;

    public Task(String[] fields) {
        text = fields[0];
        status = fields[1];
        creationTime = Integer.parseInt(fields[2]);
        updateTime = Integer.parseInt(fields[3]);
    }

    @Override
    public String toString() {
        return String.format(
            "%s\t%s\t%d\t%d",
            text, status, creationTime, updateTime);
    }
}

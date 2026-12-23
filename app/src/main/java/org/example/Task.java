package org.example;

/**
 * Task
 */
public class Task {
    public enum Status {
        DONE,
        TODO,
        IN_PROGRESS
    };
    
    private int id;
    private String text;
    Status status;
    private int creationTime;
    private int updateTime;

    public Task(int id, String text, Status status, int creationTime, int updateTime) {
        this.id = id;
        this.text = text;
        this.status = status;
        this.creationTime = creationTime;
        this.updateTime = updateTime;
    }

    public Task(int id, String text) {
        this.id = id;
        this.text = text;
        status = Status.TODO;
        creationTime = updateTime = getCurrentEpochTime();
    }

    public static Status stringToStatus(String string) {
        switch (string) {
            case "done":
                return Status.DONE;

            case "todo":
                return Status.TODO;

            default:
                return Status.IN_PROGRESS;
        }
    }

    public static String statusToString(Status status) {
        switch (status) {
            case DONE:
                return "done";

            case TODO:
                return "todo";

            default:
                return "in-progress";
        }
    }

    private int getCurrentEpochTime() {
        return 5;
    }

    @Override
    public String toString() {
        return String.format(
                "%d\t%s\t%s\t%d\t%d",
                id,
                text,
                status,
                creationTime,
                updateTime);
    }

    public String toPrettyString() {
        return String.format(
            "%d\t%s\t%s\t%s\t%s",
            id,
            text,
            statusToString(status),
            formatEpochTime(creationTime),
            formatEpochTime(updateTime)
        );
    }

    private String formatEpochTime(int fromEpoch) {
        return "Monday";
    }
}

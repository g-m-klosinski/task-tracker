package org.example;

/**
 * Task
 */
public class Task {
    private String text;

    public Task(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return text;
    }
}

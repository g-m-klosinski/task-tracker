package org.example;

import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * Repository
 */
public class Repository {
    private ArrayList<Task> tasks = new ArrayList<>();
    private final File file;

    public Repository(String fileName){
        this.file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                tasks.add(new Task(line));
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void list() {
        System.out.println(tasks);
    }
}

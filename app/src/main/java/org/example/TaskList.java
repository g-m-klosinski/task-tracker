package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.LinkedList;

/**
 * Repository
 */
public class TaskList extends LinkedList<Task> {
	private File storage;

	public TaskList(String fileName) {
		storage = new File(fileName);

		if (!storage.exists()) {
			return;
		}

		Scanner scanner;
		try {
			scanner = new Scanner(storage);
		} catch (FileNotFoundException e) {
			return;
		}
		while (scanner.hasNextLine()) {
			String line = scanner.nextLine();
			String[] fields = line.split("\t", -1);

			Task.Status status = Task.stringToStatus(fields[2]);

			add(new Task(
					Integer.parseInt(fields[0]),
					fields[1],
					status,
					Integer.parseInt(fields[3]),
					Integer.parseInt(fields[4])));
		}
	}

	public void print() {
		this.stream()
				.map(Task::toPrettyString)
				.forEach(System.out::println);
	}

	public void dump() {
		try {
			FileWriter writer;

			writer = new FileWriter(storage);

			for (Task task : this) {
				writer.write(task.toString());
				writer.write("\n");
			}

			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void add(String text) {
		add(new Task(size(), text));
	}
}

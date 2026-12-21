package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * Repository
 */
public class TaskList extends ArrayList<Task> {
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
			add(new Task(fields));
		}
	}

	public void print() {
		this.stream()
				.forEach(System.out::println);
	}
}

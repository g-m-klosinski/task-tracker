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
			add(new Task(fields));
		}
	}

	public void print() {
		this.stream()
				.forEach(System.out::println);
	}

	public void dump() {
		try {
			FileWriter writer;

			writer = new FileWriter(storage);

			for (Task task : this) {
				writer.write(task.toString());;
			}
	
			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}

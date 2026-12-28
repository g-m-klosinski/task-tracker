package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.regex.MatchResult;
import java.util.stream.Stream;
import java.util.Iterator;
import java.util.LinkedList;

/**
 * Repository
 */
public class TaskList extends LinkedList<Task> {
	private File storage;

	public TaskList(String fileName) {
		storage = new File(fileName);
	}

	private void fetch() {
		if (!storage.exists()) {
			return;
		}

		Scanner scanner;
		try {
			scanner = new Scanner(storage);
		} catch (FileNotFoundException e) {
			return;
		}
		Stream<MatchResult> tasks = scanner.findAll("\\{[^{}]*\\}");

		tasks.forEach(result -> this.add(Task.fromJson(result.group())));
		scanner.close();
	}

	public void print() {
		this.stream()
				.map(task -> task.toPrettyString())
				.forEach(System.out::println);
	}

	public void dump() {
		try {
			FileWriter writer;

			writer = new FileWriter(storage);

			writer.write("[\n");

			for (Iterator<Task> it = iterator(); it.hasNext();) {
				writer.write(it.next().toJson());
				if (it.hasNext()) {
					writer.write(",");
				}
				writer.write("\n");
			}

			writer.write("]");

			writer.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void add(String text) {
		fetch();
		add(new Task(size(), text));
	}

	public void list() {
		fetch();
		print();
	}

    public void list(String status) {
		fetch();
		this.stream()
		.filter(task -> task.status.equals(status))
		.map(task -> task.toPrettyString())
		.forEach(System.out::println);
	}
}

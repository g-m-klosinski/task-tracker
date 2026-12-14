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

	public Repository(String fileName) {
		this.file = new File(fileName);

		if (!file.exists()) {
			return;
		}

		try (Scanner scanner = new Scanner(file)) {
			while (scanner.hasNextLine()) {
				String line = scanner.nextLine();
				String[] fields = line.split("\t", -1);
				tasks.add(new Task(fields));
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public void list() {
		System.out.println(tasks);
	}

	public void handle(String[] args) {
		String command = args[0];

		switch (command) {
			case "list":
				list();
				break;
		
			default:
				break;
		}
	}
}

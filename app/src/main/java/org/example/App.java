package org.example;

import java.util.Set;
import java.util.TreeSet;

public class App {
	final static String PROJECT_NAME = "task-cli";

	final static String USAGE = String.format(
			"USAGE: %s <command> [<args>]",
			PROJECT_NAME);
	final static String UNRECOGNITION_FORMAT = String.format(
			"%s: unrecognized option '%%s'",
			PROJECT_NAME);
	final static String HELP_REFERENCE = String.format(
			"Try '%s --help' for more information.",
			PROJECT_NAME);
	final static String HELP = """
			Manages tasks.""";

	public static void main(String[] args) {
		validateArguments(args);

		handleCommand(args);

	}

	private static boolean validateArguments(String[] args) {

		if (args.length < 1) {
			System.out.println(USAGE);
			System.out.println(HELP_REFERENCE);
			return false;
		}

		final Set<String> commandList = new TreeSet<>();
		
		commandList.add("list");
		commandList.add("mark-in-progress");
		commandList.add("mark-done");
		commandList.add("add");
		commandList.add("update");
		commandList.add("delete");
		commandList.add("--help");
		
		String command = args[0];

		if (!commandList.contains(command)) {
			final String UNRECOGNITION = String.format(
					UNRECOGNITION_FORMAT,
					command);
			System.out.println(UNRECOGNITION);
			System.out.println(USAGE);
			System.out.println(HELP_REFERENCE);

			return false;
		}

		return true;
	}

	public static void handleCommand(String[] args) {
		String command = args[0];

		if (command.equals("--help")) {
			System.out.println(USAGE);
			System.out.println(HELP);
		}

		Repository tasks = new Repository("tasks.tsv");

		switch (command) {
			case "list":
				tasks.list();
				break;

			case "add":
				break;

			default:
				throw new RuntimeException(
						String.format(
								"'%s' command is missing a handler code",
								command));
		}
	}
}

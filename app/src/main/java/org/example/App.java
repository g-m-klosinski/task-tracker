package org.example;

public class App {
	final static String PROJECT_NAME = "task-cli";

	final static String USAGE = String.format(
			"USAGE: %s <command> [<args>]",
			PROJECT_NAME);
	final static String VALIDITY_FORMAT = String.format(
			"%s: invalid %%s '%%s'",
			PROJECT_NAME);
	final static String MISS_FORMAT = String.format(
			"%s: missing arguments for %%s",
			PROJECT_NAME);
	final static String HELP_REFERENCE = String.format(
			"Try '%s --help' for more information.",
			PROJECT_NAME);
	final static String HELP = """
			Manages tasks.""";

	public static void main(String[] args) {
		try {
			String command = args[0];

			if (command.equals("help")) {
				System.out.println(USAGE);
				System.out.println(HELP);
			}

			Repository tasks = new Repository("tasks.tsv");

			tasks.handle(args);
		} catch (IndexOutOfBoundsException exception) {
			System.out.println(USAGE);
			System.out.println(HELP_REFERENCE);
		} 
	}
}

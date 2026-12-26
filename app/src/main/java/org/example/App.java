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
			"Try '%s help' for more information.",
			PROJECT_NAME);
	final static String HELP = """
			Manages tasks.""";

	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println(USAGE);
			System.out.println(HELP_REFERENCE);
			return;
		}

		String command = args[0];

		if (command.equals("help")) {
			System.out.println(USAGE);
			System.out.println(HELP);
			return;
		}

		TaskList tasks = new TaskList("tasks.json");

		if (command.equals("list")) {
			tasks.print();
			return;
		}

		switch (command) {
			case "add":
				if (args.length < 2){
					System.out.println(
						String.format(MISS_FORMAT, command)
					);
					return;
				}
				final String text = args[1];

				tasks.add(text);
				break;

			default:
				System.out.println(
						String.format(VALIDITY_FORMAT, "command", command));
				System.out.println(HELP_REFERENCE);
				return;
		}

		tasks.dump();
	}
}

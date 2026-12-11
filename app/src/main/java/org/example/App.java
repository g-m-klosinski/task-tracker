package org.example;

import java.util.Set;
import java.util.TreeSet;

public class App {
    public static void main(String[] args) {
        final String PROJECT_NAME = "task-cli";

        final String USAGE = String.format(
                "USAGE: %s <command> [<args>]",
                PROJECT_NAME);
        final String UNRECOGNITION_FORMAT = String.format(
                "%s: unrecognized option '%%s'",
                PROJECT_NAME);
        final String HELP_REFERENCE = String.format(
                "Try '%s --help' for more information.",
                PROJECT_NAME);
        final String HELP = """
                Manages tasks.""";

        if (args.length < 1) {
            System.out.println(USAGE);
            System.out.println(HELP_REFERENCE);
            return;
        }

        String command = args[0];

        final Set<String> commandList = new TreeSet<>();

        commandList.add("list");
        commandList.add("mark-in-progress");
        commandList.add("mark-done");
        commandList.add("add");
        commandList.add("update");
        commandList.add("delete");
        commandList.add("--help");

        if (!commandList.contains(command)) {
            final String UNRECOGNITION = String.format(
                    UNRECOGNITION_FORMAT,
                    command);
            System.out.println(UNRECOGNITION);
            System.out.println(USAGE);
            System.out.println(HELP_REFERENCE);

            return;
        }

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
									
            default:
                throw new RuntimeException(
                        String.format(
                                "'%s' command is missing a handler code",
                                command));
        }
    }
}

package org.example;

public class App {
    public static void main(String[] args) {
        final String PROJECT_NAME = "task-tracker";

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

        switch (command) {
            case "list":
                System.out.println("Do something");
                System.out.println("Do something else");
                break;

            case "--help":
                System.out.println(USAGE);
                System.out.println(HELP);
                break;

            default:
                final String UNRECOGNITION = String.format(
                        UNRECOGNITION_FORMAT,
                        command);
                System.out.println(UNRECOGNITION);
                System.out.println(USAGE);
                System.out.println(HELP_REFERENCE);
                break;
        }
    }
}

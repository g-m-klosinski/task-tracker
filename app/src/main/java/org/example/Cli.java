package org.example;

public class Cli {
    String[] args;

    public Cli(String[] args) {
        this.args = args;
    }

    public void handle() {
        String command = extractCommand(args);

        TaskList tasks = new TaskList(Config.FILE_NAME);

        switch (command) {
            case "help":
                handleHelp();
                break;
            case "list":
                handleList(tasks);
                break;
            case "add":
                handleAdd(tasks);
                break;
            default:
                reportInvalidCommand(command);
                break;
        }
    }

    private String extractCommand(String[] args) {
        if (args.length == 0) {
            System.out.println(Messages.USAGE);
            System.out.println(Messages.HELP_REFERENCE);
            System.exit(1);
        }
        return args[0];
    }

    private void handleHelp() {
        System.out.println(Messages.USAGE);
        System.out.println(Messages.HELP);
    }

    private void handleList(TaskList tasks) {
        if (args.length == 1) {
            tasks.list();
        } else {
            tasks.list(args[1]);
        }
    }

    private void handleAdd(TaskList tasks) {
        if (args.length == 1) {
            System.out.println(
                    String.format(Messages.MISS_FORMAT, args[0]));
            return;
        }
        final String text = args[1];

        tasks.add(text);
        tasks.dump();
    }

    private void reportInvalidCommand(String command) {
        System.out.println(
                String.format(Messages.VALIDITY_FORMAT, "command", command));
        System.out.println(Messages.HELP_REFERENCE);
    }

}

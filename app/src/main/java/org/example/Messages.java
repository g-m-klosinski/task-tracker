package org.example;

public record Messages() {
  final static String USAGE = String.format(
            "USAGE: %s <command> [<args>]",
            Config.PROJECT_NAME);
    final static String VALIDITY_FORMAT = String.format(
            "%s: invalid %%s '%%s'",
            Config.PROJECT_NAME);
    final static String MISS_FORMAT = String.format(
            "%s: missing arguments for %%s",
            Config.PROJECT_NAME);
    final static String HELP_REFERENCE = String.format(
            "Try '%s help' for more information.",
            Config.PROJECT_NAME);
    final static String HELP = """
            Manages tasks.""";

}

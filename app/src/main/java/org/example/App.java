package org.example;

public class App {
    public static void main(String[] args) {
        String command = args[0];

        switch (command) {
            case "list":
                System.out.println("Do something");
                System.out.println("Do something else");
                break;
        
            default:
                System.out.println("Unknown command: " + command);
                break;
        }
    }
}

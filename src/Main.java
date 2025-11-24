import enums.LogLevel;
import factory.LoggerFactory;
import interfaces.Subscriber;
import logger.Logger;
import subscribers.ConsoleSubscriber;
import subscribers.FileSubscriber;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Logging Framework");

        // Create logger chain using factory
        Logger loggerChain = LoggerFactory.createLoggerChain();

        // Create subscribers
        Subscriber consoleSubscriber = new ConsoleSubscriber();
        Subscriber fileSubscriber = new FileSubscriber("log.txt");

        // Subscribe to all loggers in the chain
        Logger current = loggerChain;
        while(current != null) {
            current.subscriber(consoleSubscriber);
            current.subscriber(fileSubscriber);
            current = current.getNextLogger();
        }

        System.out.println("--- Logging at various levels ---\n");

        // Test logging at different levels
        loggerChain.log(LogLevel.DEBUG, "This is a debug message");
        System.out.println();

        loggerChain.log(LogLevel.INFO, "Application started successfully");
        System.out.println();

        loggerChain.log(LogLevel.WARN, "Low memory warning");
        System.out.println();

        loggerChain.log(LogLevel.ERROR, "Failed to connect to database");
        System.out.println();

        loggerChain.log(LogLevel.FATAL, "System crash - critical error");
        System.out.println();

        System.out.println("--- Demonstrating Chain of Responsibility ---");
        System.out.println("When we log at INFO level, only INFO and higher loggers handle it:\n");
        loggerChain.log(LogLevel.INFO, "This will be handled by INFO, WARN, ERROR, and FATAL loggers");
    }
}
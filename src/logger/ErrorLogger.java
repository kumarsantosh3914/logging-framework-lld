package logger;

import enums.LogLevel;

public class ErrorLogger extends Logger {
    public ErrorLogger() {
        super(LogLevel.ERROR);
    }

    @Override
    protected void write(String message) {
        System.out.println("Error Logger: " + message);
    }
}

package logger;

import enums.LogLevel;

public class DebugLogger extends Logger {
    public DebugLogger() {
        super(LogLevel.DEBUG);
    }

    @Override
    protected void write(String message) {
        System.out.println("Debug Logger: " + message);
    }
}

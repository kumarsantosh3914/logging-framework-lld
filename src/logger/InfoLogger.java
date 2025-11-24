package logger;

import enums.LogLevel;

public class InfoLogger extends Logger {
    public InfoLogger() {
        super(LogLevel.INFO);
    }

    @Override
    protected void write(String message) {
        System.out.println("Info Logger: " + message);
    }
}

package logger;

import enums.LogLevel;

public class WarnLogger extends Logger {
    public WarnLogger() {
        super(LogLevel.WARN);
    }

    @Override
    protected void write(String message) {
        System.out.println("Warn Logger: " + message);
    }
}

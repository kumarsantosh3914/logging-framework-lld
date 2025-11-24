package logger;

import enums.LogLevel;
import interfaces.Subscriber;

import java.util.ArrayList;
import java.util.List;

public abstract class Logger {
    protected LogLevel level;
    private Logger nextLogger;
    private final List<Subscriber> subscribers = new ArrayList<>();

    public Logger(LogLevel level) {
        this.level = level;
    }

    public void setNextLogger(Logger nextLogger) {
        this.nextLogger = nextLogger;
    }

    public Logger getNextLogger() {
        return this.nextLogger;
    }

    public void subscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscriber(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }

    protected void notifySubscribers(String message) {
        for(Subscriber subscriber : subscribers) {
            subscriber.update(message);
        }
    }

    public void log(LogLevel level, String message) {
        if(this.level.getSeverity() <= level.getSeverity()) {
            write(message);
            notifySubscribers(formatMessage(level, message));
        }
        if(nextLogger != null) {
            nextLogger.log(level, message);
        }
    }

    protected String formatMessage(LogLevel level, String message) {
        return String.format("[%s] %s", level, message);
    }

    protected abstract void write(String message);
}

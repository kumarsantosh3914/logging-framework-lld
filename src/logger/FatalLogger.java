package logger;

public class FatalLogger extends Logger {
    public FatalLogger() {
        super(enums.LogLevel.FATAL);
    }

    @Override
    protected void write(String message) {
        System.out.println("Fatal Logger: " + message);
    }
}

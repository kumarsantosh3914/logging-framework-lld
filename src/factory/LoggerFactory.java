package factory;

import logger.DebugLogger;
import logger.ErrorLogger;
import logger.InfoLogger;
import logger.Logger;

public class LoggerFactory {
    public static Logger createLoggerChain() {
        Logger debugLogger = new DebugLogger();
        Logger warnLogger = new DebugLogger();
        Logger errorLogger = new ErrorLogger();
        Logger infoLogger = new InfoLogger();
        Logger fatalLogger = new DebugLogger();

        debugLogger.setNextLogger(infoLogger);
        infoLogger.setNextLogger(warnLogger);
        warnLogger.setNextLogger(errorLogger);
        errorLogger.setNextLogger(fatalLogger);

        return debugLogger;
    }
}

package ch.qos.logback.classic.boolex;

public class OnErrorEvaluator extends ch.qos.logback.core.boolex.EventEvaluatorBase {
    public OnErrorEvaluator() {
        super();
    }

    public boolean evaluate(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        ch.qos.logback.classic.Level level = iLoggingEvent.getLevel();
        int value = level.levelInt;
        if (value < 40000) {
            return false;
        }
        return true;
    }

    public boolean evaluate(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.evaluate(iLoggingEvent);
    }
}

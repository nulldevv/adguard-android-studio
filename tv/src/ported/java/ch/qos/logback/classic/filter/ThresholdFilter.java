package ch.qos.logback.classic.filter;

public class ThresholdFilter extends ch.qos.logback.core.filter.Filter {
    ch.qos.logback.classic.Level level;

    public ThresholdFilter() {
        super();
    }

    public ch.qos.logback.core.spi.FilterReply decide(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        boolean flag = this.isStarted();
        if (flag) {
            ch.qos.logback.classic.Level level = iLoggingEvent.getLevel();
            ch.qos.logback.classic.Level level2 = this.level;
            boolean flag2 = level.isGreaterOrEqual(level2);
            if (!flag2) {
                return ch.qos.logback.core.spi.FilterReply.DENY;
            }
            return ch.qos.logback.core.spi.FilterReply.NEUTRAL;
        }
        return ch.qos.logback.core.spi.FilterReply.NEUTRAL;
    }

    public ch.qos.logback.core.spi.FilterReply decide(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.decide(iLoggingEvent);
    }

    public void setLevel(String text) {
        ch.qos.logback.classic.Level level = ch.qos.logback.classic.Level.toLevel(text);
        this.level = level;
    }

    public void start() {
        ch.qos.logback.classic.Level level2 = this.level;
        if (level2 == null) {
            return;
        }
        super.start();
    }
}

package ch.qos.logback.classic.filter;

public class LevelFilter extends ch.qos.logback.core.filter.AbstractMatcherFilter {
    ch.qos.logback.classic.Level level;

    public LevelFilter() {
        super();
    }

    public ch.qos.logback.core.spi.FilterReply decide(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        boolean flag = this.isStarted();
        if (flag) {
            ch.qos.logback.classic.Level level = iLoggingEvent.getLevel();
            ch.qos.logback.classic.Level level2 = this.level;
            boolean flag2 = level.equals((Object) level2);
            if (!flag2) {
                return this.onMismatch;
            }
            return this.onMatch;
        }
        return ch.qos.logback.core.spi.FilterReply.NEUTRAL;
    }

    public ch.qos.logback.core.spi.FilterReply decide(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.decide(iLoggingEvent);
    }

    public void setLevel(ch.qos.logback.classic.Level level) {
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

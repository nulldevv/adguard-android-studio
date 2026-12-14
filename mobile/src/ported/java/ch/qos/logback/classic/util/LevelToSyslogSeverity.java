package ch.qos.logback.classic.util;

public class LevelToSyslogSeverity {
    public LevelToSyslogSeverity() {}

    public static int convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        ch.qos.logback.classic.Level level = iLoggingEvent.getLevel();
        int value = level.levelInt;
        if (value == 5000) {
            return 7;
        }
        if (value == 10000) {
            return 7;
        }
        if (value == 20000) {
            return 6;
        }
        if (value == 30000) {
            return 4;
        }
        if (value != 40000) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Level ");
            stringBuilder.append((Object) level);
            stringBuilder.append(" is not a valid level for a printing method");
            String text = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return 3;
    }
}

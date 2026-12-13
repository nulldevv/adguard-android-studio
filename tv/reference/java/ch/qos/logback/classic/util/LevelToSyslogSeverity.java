package ch.qos.logback.classic.util;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;

/* JADX INFO: loaded from: classes.dex */
public class LevelToSyslogSeverity {
    public static int convert(ILoggingEvent iLoggingEvent) {
        Level level = iLoggingEvent.getLevel();
        int i9 = level.levelInt;
        if (i9 == 5000 || i9 == 10000) {
            return 7;
        }
        if (i9 == 20000) {
            return 6;
        }
        if (i9 == 30000) {
            return 4;
        }
        if (i9 == 40000) {
            return 3;
        }
        throw new IllegalArgumentException("Level " + level + " is not a valid level for a printing method");
    }
}

package ch.qos.logback.core.rolling.helper;

public class SizeAndTimeBasedArchiveRemover extends ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover {
    public SizeAndTimeBasedArchiveRemover(ch.qos.logback.core.rolling.helper.FileNamePattern fileNamePattern, ch.qos.logback.core.rolling.helper.RollingCalendar rollingCalendar, ch.qos.logback.core.rolling.helper.FileProvider fileProvider) {
        super(fileNamePattern, rollingCalendar, fileProvider);
    }
}

package ch.qos.logback.core.rolling;

public interface TimeBasedFileNamingAndTriggeringPolicy extends ch.qos.logback.core.rolling.TriggeringPolicy, ch.qos.logback.core.spi.ContextAware {
    ch.qos.logback.core.rolling.helper.ArchiveRemover getArchiveRemover();

    String getCurrentPeriodsFileNameWithoutCompressionSuffix();

    long getCurrentTime();

    String getElapsedPeriodsFileName();

    void setCurrentTime(long value);

    void setTimeBasedRollingPolicy(ch.qos.logback.core.rolling.TimeBasedRollingPolicy timeBasedRollingPolicy);
}

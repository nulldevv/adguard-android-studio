package ch.qos.logback.core;

public interface Context extends ch.qos.logback.core.spi.PropertyContainer {
    void addScheduledFuture(java.util.concurrent.ScheduledFuture scheduledFuture);

    long getBirthTime();

    Object getConfigurationLock();

    java.util.Map getCopyOfPropertyMap();

    java.util.concurrent.ExecutorService getExecutorService();

    String getName();

    Object getObject(String text);

    String getProperty(String text);

    java.util.concurrent.ScheduledExecutorService getScheduledExecutorService();

    ch.qos.logback.core.status.StatusManager getStatusManager();

    void putObject(String text, Object object);

    void putProperty(String text, String text2);

    void register(ch.qos.logback.core.spi.LifeCycle lifeCycle);

    void setName(String text);
}

package ch.qos.logback.core.rolling;

public abstract class TriggeringPolicyBase extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.rolling.TriggeringPolicy {
    private boolean start;

    public TriggeringPolicyBase() {
        super();
    }

    public boolean isStarted() {
        return this.start;
    }

    public void start() {
        this.start = true;
    }

    public void stop() {
        this.start = false;
    }
}

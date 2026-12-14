package ch.qos.logback.classic.turbo;

public abstract class TurboFilter extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.spi.LifeCycle {
    private String name;
    boolean start;

    public TurboFilter() {
        super();
        this.start = false;
    }

    public abstract ch.qos.logback.core.spi.FilterReply decide(o9.f item, ch.qos.logback.classic.Logger logger, ch.qos.logback.classic.Level level, String text, Object[] array, Throwable throwable);

    public String getName() {
        return this.name;
    }

    public boolean isStarted() {
        return this.start;
    }

    public void setName(String text) {
        this.name = text;
    }

    public void start() {
        this.start = true;
    }

    public void stop() {
        this.start = false;
    }
}

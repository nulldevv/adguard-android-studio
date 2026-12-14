package ch.qos.logback.core.filter;

public abstract class Filter extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.spi.LifeCycle {
    private String name;
    boolean start;

    public Filter() {
        super();
        this.start = false;
    }

    public abstract ch.qos.logback.core.spi.FilterReply decide(Object object);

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

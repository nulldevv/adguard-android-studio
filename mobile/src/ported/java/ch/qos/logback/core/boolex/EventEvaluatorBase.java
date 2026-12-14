package ch.qos.logback.core.boolex;

public abstract class EventEvaluatorBase extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.boolex.EventEvaluator {
    String name;
    boolean started;

    public EventEvaluatorBase() {
        super();
    }

    public String getName() {
        return this.name;
    }

    public boolean isStarted() {
        return this.started;
    }

    public void setName(String text) {
        String text2 = this.name;
        if (text2 != null) {
            IllegalStateException illegalStateException = new IllegalStateException("name has been already set");
            throw illegalStateException;
        }
        this.name = text;
    }

    public void start() {
        this.started = true;
    }

    public void stop() {
        this.started = false;
    }
}

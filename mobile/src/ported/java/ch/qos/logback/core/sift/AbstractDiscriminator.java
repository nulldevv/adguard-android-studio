package ch.qos.logback.core.sift;

public abstract class AbstractDiscriminator extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.sift.Discriminator {
    protected boolean started;

    public AbstractDiscriminator() {
        super();
    }

    public boolean isStarted() {
        return this.started;
    }

    public void start() {
        this.started = true;
    }

    public void stop() {
        this.started = false;
    }
}

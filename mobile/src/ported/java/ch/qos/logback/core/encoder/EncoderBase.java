package ch.qos.logback.core.encoder;

public abstract class EncoderBase extends ch.qos.logback.core.spi.ContextAwareBase implements ch.qos.logback.core.encoder.Encoder {
    protected boolean started;

    public EncoderBase() {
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

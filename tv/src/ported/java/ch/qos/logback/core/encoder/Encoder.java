package ch.qos.logback.core.encoder;

public interface Encoder extends ch.qos.logback.core.spi.ContextAware, ch.qos.logback.core.spi.LifeCycle {
    byte[] encode(Object object);

    byte[] footerBytes();

    byte[] headerBytes();
}

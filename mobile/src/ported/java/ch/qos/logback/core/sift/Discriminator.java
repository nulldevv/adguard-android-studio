package ch.qos.logback.core.sift;

public interface Discriminator extends ch.qos.logback.core.spi.LifeCycle {
    String getDiscriminatingValue(Object object);

    String getKey();
}

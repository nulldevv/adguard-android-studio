package ch.qos.logback.core.spi;

public interface PropertyContainer {
    java.util.Map getCopyOfPropertyMap();

    String getProperty(String text);
}

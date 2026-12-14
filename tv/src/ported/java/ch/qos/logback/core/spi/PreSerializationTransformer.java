package ch.qos.logback.core.spi;

public interface PreSerializationTransformer {
    java.io.Serializable transform(Object object);
}

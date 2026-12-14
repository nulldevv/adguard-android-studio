package ch.qos.logback.core;

public interface Layout extends ch.qos.logback.core.spi.ContextAware, ch.qos.logback.core.spi.LifeCycle {
    String doLayout(Object object);

    String getContentType();

    String getFileFooter();

    String getFileHeader();

    String getPresentationFooter();

    String getPresentationHeader();
}

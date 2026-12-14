package ch.qos.logback.classic.sift;

public class ContextBasedDiscriminator extends ch.qos.logback.core.sift.AbstractDiscriminator {
    private static final String KEY = "contextName";
    private String defaultValue;

    public ContextBasedDiscriminator() {
        super();
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

    public String getDiscriminatingValue(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        ch.qos.logback.classic.spi.LoggerContextVO loggerContextVO = iLoggingEvent.getLoggerContextVO();
        String text = loggerContextVO.getName();
        if (text != null) {
            return text;
        }
        return this.defaultValue;
    }

    public String getDiscriminatingValue(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.getDiscriminatingValue(iLoggingEvent);
    }

    public String getKey() {
        return "contextName";
    }

    public void setDefaultValue(String text) {
        this.defaultValue = text;
    }

    public void setKey(String text) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Key cannot be set. Using fixed key contextName");
        throw unsupportedOperationException;
    }
}

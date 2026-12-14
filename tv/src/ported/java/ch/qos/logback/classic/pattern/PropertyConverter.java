package ch.qos.logback.classic.pattern;

public final class PropertyConverter extends ch.qos.logback.classic.pattern.ClassicConverter {
    String key;

    public PropertyConverter() {
        super();
    }

    public String convert(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        String text = this.key;
        if (text != null) {
            ch.qos.logback.classic.spi.LoggerContextVO loggerContextVO = iLoggingEvent.getLoggerContextVO();
            java.util.Map map = loggerContextVO.getPropertyMap();
            String text2 = this.key;
            Object object = map.get((Object) text2);
            String text3 = (String) object;
            if (text3 == null) {
                String text4 = this.key;
                return System.getProperty(text4);
            }
            return text3;
        }
        return "Property_HAS_NO_KEY";
    }

    public String convert(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.convert(iLoggingEvent);
    }

    public void start() {
        String text = this.getFirstOption();
        if (text == null) {
            return;
        }
        this.key = text;
        super.start();
    }
}

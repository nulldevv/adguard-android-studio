package ch.qos.logback.classic.layout;

public class TTLLLayout extends ch.qos.logback.core.LayoutBase {
    ch.qos.logback.core.util.CachingDateFormatter cachingDateFormatter;
    ch.qos.logback.classic.pattern.ThrowableProxyConverter tpc;

    public TTLLLayout() {
        super();
        ch.qos.logback.core.util.CachingDateFormatter cachingDateFormatter = new ch.qos.logback.core.util.CachingDateFormatter("HH:mm:ss.SSS");
        this.cachingDateFormatter = cachingDateFormatter;
        ch.qos.logback.classic.pattern.ThrowableProxyConverter throwableProxyConverter = new ch.qos.logback.classic.pattern.ThrowableProxyConverter();
        this.tpc = throwableProxyConverter;
    }

    public String doLayout(ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent) {
        boolean flag = this.isStarted();
        if (flag) {
            StringBuilder stringBuilder = new StringBuilder();
            long value = iLoggingEvent.getTimeStamp();
            ch.qos.logback.core.util.CachingDateFormatter cachingDateFormatter2 = this.cachingDateFormatter;
            String text = cachingDateFormatter2.format(value);
            stringBuilder.append(text);
            stringBuilder.append(" [");
            String text2 = iLoggingEvent.getThreadName();
            stringBuilder.append(text2);
            stringBuilder.append("] ");
            ch.qos.logback.classic.Level level = iLoggingEvent.getLevel();
            String text3 = level.toString();
            stringBuilder.append(text3);
            stringBuilder.append(" ");
            String text4 = iLoggingEvent.getLoggerName();
            stringBuilder.append(text4);
            stringBuilder.append(" - ");
            String text5 = iLoggingEvent.getFormattedMessage();
            stringBuilder.append(text5);
            String text6 = ch.qos.logback.core.CoreConstants.LINE_SEPARATOR;
            stringBuilder.append(text6);
            ch.qos.logback.classic.spi.IThrowableProxy iThrowableProxy = iLoggingEvent.getThrowableProxy();
            if (iThrowableProxy == null) {
                return stringBuilder.toString();
            }
            ch.qos.logback.classic.pattern.ThrowableProxyConverter throwableProxyConverter = this.tpc;
            String text7 = throwableProxyConverter.convert(iLoggingEvent);
            stringBuilder.append(text7);
            return stringBuilder.toString();
        }
        return "";
    }

    public String doLayout(Object object) {
        ch.qos.logback.classic.spi.ILoggingEvent iLoggingEvent = (ch.qos.logback.classic.spi.ILoggingEvent) object;
        return this.doLayout(iLoggingEvent);
    }

    public void start() {
        ch.qos.logback.classic.pattern.ThrowableProxyConverter throwableProxyConverter = this.tpc;
        throwableProxyConverter.start();
        super.start();
    }
}

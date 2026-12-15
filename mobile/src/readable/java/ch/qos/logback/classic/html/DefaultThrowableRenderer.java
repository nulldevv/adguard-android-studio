package ch.qos.logback.classic.html;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.IThrowableProxy;
import ch.qos.logback.classic.spi.StackTraceElementProxy;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.helpers.Transform;
import ch.qos.logback.core.html.IThrowableRenderer;

public class DefaultThrowableRenderer implements IThrowableRenderer {
    static final String TRACE_PREFIX = "<br />&nbsp;&nbsp;&nbsp;&nbsp;";

    public void printFirstLine(StringBuilder builder, IThrowableProxy iThrowableProxy) {
        if (iThrowableProxy.getCommonFrames() > 0) {
            builder.append("<br />");
            builder.append("Caused by: ");
        }

        builder.append(iThrowableProxy.getClassName());
        builder.append(": ");
        builder.append(Transform.escapeTags(iThrowableProxy.getMessage()));
        builder.append(CoreConstants.LINE_SEPARATOR);
    }

    public void render(StringBuilder builder, ILoggingEvent iLoggingEvent) {
        IThrowableProxy throwableProxy = iLoggingEvent.getThrowableProxy();
        builder.append("<tr><td class=\"Exception\" colspan=\"6\">");

        while (throwableProxy != null) {
            this.render(builder, throwableProxy);
            throwableProxy = throwableProxy.getCause();
        }

        builder.append("</td></tr>");
    }

    public void render(StringBuilder builder, IThrowableProxy iThrowableProxy) {
        this.printFirstLine(builder, iThrowableProxy);
        int commonFrames = iThrowableProxy.getCommonFrames();
        StackTraceElementProxy[] stackTraceElementProxyArray = iThrowableProxy.getStackTraceElementProxyArray();

        for (int index = 0; index < stackTraceElementProxyArray.length - commonFrames; index++) {
            StackTraceElementProxy stackTraceElementProxy = stackTraceElementProxyArray[index];
            builder.append("<br />&nbsp;&nbsp;&nbsp;&nbsp;");
            builder.append(Transform.escapeTags(stackTraceElementProxy.toString()));
            builder.append(CoreConstants.LINE_SEPARATOR);
        }

        if (commonFrames > 0) {
            builder.append("<br />&nbsp;&nbsp;&nbsp;&nbsp;");
            builder.append("\t... ");
            builder.append(commonFrames);
            builder.append(" common frames omitted");
            builder.append(CoreConstants.LINE_SEPARATOR);
        }
    }

    public void render(StringBuilder builder, Object value) {
        this.render(builder, (ILoggingEvent)value);
    }
}

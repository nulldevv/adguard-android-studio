package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.spi.IThrowableProxy;
import ch.qos.logback.classic.spi.ThrowableProxyUtil;
import ch.qos.logback.core.CoreConstants;

public class RootCauseFirstThrowableProxyConverter extends ExtendedThrowableProxyConverter {
    public void recursiveAppendRootCauseFirst(StringBuilder builder, String text, int number, IThrowableProxy iThrowableProxy) {
        String text2 = text;
        if (iThrowableProxy.getCause() != null) {
            this.recursiveAppendRootCauseFirst(builder, text, number, iThrowableProxy.getCause());
            text2 = null;
        }

        ThrowableProxyUtil.indent(builder, number - 1);
        if (text2 != null) {
            builder.append(text2);
        }

        ThrowableProxyUtil.subjoinFirstLineRootCauseFirst(builder, iThrowableProxy);
        builder.append(CoreConstants.LINE_SEPARATOR);
        this.subjoinSTEPArray(builder, number, iThrowableProxy);
        IThrowableProxy[] suppressed = iThrowableProxy.getSuppressed();
        if (suppressed != null) {
            int number2 = suppressed.length;

            for (int index = 0; index < number2; index++) {
                this.recursiveAppendRootCauseFirst(builder, "Suppressed: ", number + 1, suppressed[index]);
            }
        }
    }

    public String throwableProxyToString(IThrowableProxy iThrowableProxy) {
        StringBuilder builder = new StringBuilder(2048);
        this.recursiveAppendRootCauseFirst(builder, null, 1, iThrowableProxy);
        return builder.toString();
    }
}

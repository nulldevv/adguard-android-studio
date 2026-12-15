package ch.qos.logback.classic.pattern;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.Context;
import ch.qos.logback.core.pattern.Converter;
import ch.qos.logback.core.pattern.ConverterUtil;
import ch.qos.logback.core.pattern.PostCompileProcessor;

public class EnsureExceptionHandling implements PostCompileProcessor {
    public boolean chainHandlesThrowable(Converter next) {
        while (next != null) {
            if (next instanceof ThrowableHandlingConverter) {
                return true;
            }

            next = next.getNext();
        }

        return false;
    }

    public void process(Context context, Converter converter) {
        if (converter != null) {
            if (!this.chainHandlesThrowable(converter)) {
                converter = ConverterUtil.findTail(converter);
                Object value;
                if (((LoggerContext)context).isPackagingDataEnabled()) {
                    value = new ExtendedThrowableProxyConverter();
                } else {
                    value = new ThrowableProxyConverter();
                }

                converter.setNext((Converter)value);
            }
        } else {
            throw new IllegalArgumentException("cannot process empty chain");
        }
    }
}

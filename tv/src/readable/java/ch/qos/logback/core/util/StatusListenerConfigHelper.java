package ch.qos.logback.core.util;

import ch.qos.logback.core.Context;
import ch.qos.logback.core.spi.ContextAware;
import ch.qos.logback.core.spi.LifeCycle;
import ch.qos.logback.core.status.OnConsoleStatusListener;
import ch.qos.logback.core.status.StatusListener;

public class StatusListenerConfigHelper {
    public static void addOnConsoleListenerInstance(Context context, OnConsoleStatusListener onConsoleStatusListener) {
        onConsoleStatusListener.setContext(context);
        if (context.getStatusManager().add(onConsoleStatusListener)) {
            onConsoleStatusListener.start();
        }
    }

    private static void addStatusListener(Context context, String text) {
        initAndAddListener(context, createListenerPerClassName(context, text));
    }

    private static StatusListener createListenerPerClassName(Context context, String text) {
        try {
            return (StatusListener)OptionHelper.instantiateByClassName(text, StatusListener.class, context);
        } catch (Exception error) {
            error.printStackTrace();
            return null;
        }
    }

    private static void initAndAddListener(Context context, StatusListener statusListener) {
        if (statusListener != null) {
            if (statusListener instanceof ContextAware) {
                ((ContextAware)statusListener).setContext(context);
            }

            if (context.getStatusManager().add(statusListener) && statusListener instanceof LifeCycle) {
                ((LifeCycle)statusListener).start();
            }
        }
    }

    public static void installIfAsked(Context context) {
        String systemProperty = OptionHelper.getSystemProperty("logback.statusListenerClass");
        if (!OptionHelper.isEmpty(systemProperty)) {
            addStatusListener(context, systemProperty);
        }
    }
}

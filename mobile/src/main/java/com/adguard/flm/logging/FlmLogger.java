package com.adguard.flm.logging;

import java.util.Objects;
import t7.o;

public final class FlmLogger {
    public static final FlmLogger INSTANCE = new FlmLogger();
    private static volatile o callback;

    private FlmLogger() {}

    public final void setCallback(o block) {
        callback = Objects.requireNonNull(block, "block");
    }

    public static void error$flm_release$default(FlmLogger logger, String message,
                                                Throwable error, int mask, Object marker) {
        logger.error$flm_release(message, (mask & 2) != 0 ? null : error);
    }

    public final void error$flm_release(String message, Throwable error) {
        log(FlmLogLevel.Error, message, error);
    }

    public final void info$flm_release(String message) {
        log(FlmLogLevel.Info, message, null);
    }

    public final void warn$flm_release(String message) {
        log(FlmLogLevel.Warn, message, null);
    }

    private static void log(FlmLogLevel level, String message, Throwable error) {
        Objects.requireNonNull(message, "message");
        o sink = callback;
        if (sink != null) sink.invoke(level, message, error);
    }
}

package com.adguard.corelibs.logger;

import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.logger.NativeLoggerLogLevel;
import q9.c;
import q9.e;

public class NativeLogger {

    @FunctionalInterface
    public interface Callback {
        void log(int i, String str);
    }

    public interface Facade {
        default void debug(String str, Object... objArr) {
            log(NativeLoggerLogLevel.DEBUG, str, objArr);
        }

        default void error(String str, Object... objArr) {
            log(NativeLoggerLogLevel.ERROR, str, objArr);
        }

        default void info(String str, Object... objArr) {
            log(NativeLoggerLogLevel.INFO, str, objArr);
        }

        void log(NativeLoggerLogLevel nativeLoggerLogLevel, String str, Object... objArr);

        default void trace(String str, Object... objArr) {
            log(NativeLoggerLogLevel.TRACE, str, objArr);
        }

        default void warn(String str, Object... objArr) {
            log(NativeLoggerLogLevel.WARN, str, objArr);
        }
    }

    public static NativeLoggerLogLevel getDefaultLogLevel() {
        return NativeLoggerLogLevel.getByCode(getDefaultLogLevel0());
    }

    private static native int getDefaultLogLevel0();

    public static Facade getFacade(final Class<?> cls) {
        return new Facade() {
            @Override
            public final void log(NativeLoggerLogLevel nativeLoggerLogLevel, String str, Object[] objArr) {
                NativeLogger.lambda$getFacade$0(cls, nativeLoggerLogLevel, str, objArr);
            }
        };
    }

    public static void lambda$getFacade$0(Class cls, NativeLoggerLogLevel nativeLoggerLogLevel, String str, Object[] objArr) {
        c cVarA = e.a(str, objArr);
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getSimpleName());
        sb.append(' ');
        sb.append(cVarA.a());
        if (cVarA.b() != null) {
            sb.append('\n');
            sb.append(cVarA.b().toString());
            for (StackTraceElement stackTraceElement : cVarA.b().getStackTrace()) {
                sb.append('\n');
                sb.append('\t');
                sb.append(stackTraceElement.toString());
            }
        }
        log(nativeLoggerLogLevel.getCode(), sb.toString());
    }

    private static native void log(int i, String str);

    public static native void setCallback(Callback callback);

    private static native void setDefaultLogLevel(int i);

    public static void setDefaultLogLevel(NativeLoggerLogLevel nativeLoggerLogLevel) {
        setDefaultLogLevel(nativeLoggerLogLevel.getCode());
    }

    public static String formatMessage(String template, Object... args) {
        return e.a(template, args).a();
    }

    // Binary entry used by an existing callback.
    public static void a(Class type, NativeLoggerLogLevel level, String text, Object[] args) {
        lambda$getFacade$0(type, level, text, args);
    }
}

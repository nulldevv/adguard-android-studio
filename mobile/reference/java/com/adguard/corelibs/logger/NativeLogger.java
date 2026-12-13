package com.adguard.corelibs.logger;

import com.adguard.corelibs.logger.NativeLogger;
import com.adguard.corelibs.logger.NativeLoggerLogLevel;
import p457q9.FormattingTuple;
import p457q9.MessageFormatter;

/* JADX INFO: loaded from: classes2.dex */
public class NativeLogger {

    @FunctionalInterface
    public interface Callback {
        void log(int i10, String str);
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
        return new Facade() { // from class: c3.a
            @Override // com.adguard.corelibs.logger.NativeLogger.Facade
            public final void log(NativeLoggerLogLevel nativeLoggerLogLevel, String str, Object[] objArr) {
                NativeLogger.lambda$getFacade$0(cls, nativeLoggerLogLevel, str, objArr);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getFacade$0(Class cls, NativeLoggerLogLevel nativeLoggerLogLevel, String str, Object[] objArr) {
        FormattingTuple formattingTupleM37660a = MessageFormatter.m37660a(str, objArr);
        StringBuilder sb = new StringBuilder();
        sb.append(cls.getSimpleName());
        sb.append(' ');
        sb.append(formattingTupleM37660a.m37658a());
        if (formattingTupleM37660a.m37659b() != null) {
            sb.append('\n');
            sb.append(formattingTupleM37660a.m37659b().toString());
            for (StackTraceElement stackTraceElement : formattingTupleM37660a.m37659b().getStackTrace()) {
                sb.append('\n');
                sb.append('\t');
                sb.append(stackTraceElement.toString());
            }
        }
        log(nativeLoggerLogLevel.getCode(), sb.toString());
    }

    private static native void log(int i10, String str);

    public static native void setCallback(Callback callback);

    private static native void setDefaultLogLevel(int i10);

    public static void setDefaultLogLevel(NativeLoggerLogLevel nativeLoggerLogLevel) {
        setDefaultLogLevel(nativeLoggerLogLevel.getCode());
    }
}
